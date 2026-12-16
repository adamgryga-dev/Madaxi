package com.madaxi.superman.common.flight;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.client.CinematicCamera;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import com.madaxi.superman.common.network.ClientFlightInputPacket;
import com.madaxi.superman.init.ModKeyBindings;
import com.madaxi.superman.init.ModNetworking;
import com.madaxi.superman.init.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.FriendlyByteBuf;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class FlightController {
    public enum FlightState {
        GROUNDED,
        TAKING_OFF,
        FLYING,
        HOVERING,
        LANDING,
        SUPER_BOOST_CHARGING,
        SUPER_BOOST_ACTIVE,
        SUPER_BOOST_CINEMATIC
    }

    private static FlightState currentState = FlightState.GROUNDED;
    private static int flightTicks = 0;
    private static Vec3 flightVelocity = Vec3.ZERO;
    private static float pitch = 0;
    private static float yaw = 0;
    
    // Super Boost fields
    private static int superBoostPhase = 0;
    private static int superBoostTimer = 0;
    private static final int[] PHASE_DURATIONS = {20, 20, 15, 5}; // Phase 1-4 in ticks (Phase 5 is cinematic)

    public static void init() {
        // Initialize flight controller
        currentState = FlightState.GROUNDED;
        flightTicks = 0;
        flightVelocity = Vec3.ZERO;
        pitch = 0;
        yaw = 0;
        superBoostPhase = 0;
        superBoostTimer = 0;
        cinematicCameraActive = false;
        cinematicCameraPos = Vec3.ZERO;
        cinematicTargetPos = Vec3.ZERO;
        cinematicYaw = 0;
        cinematicPitch = 0;
        SupermanMod.LOGGER.info("FlightController initialized");
    }
    private static final int CINEMATIC_DURATION = 40; // 2 seconds = 40 ticks
    
    // Cinematic camera fields
    private static boolean cinematicCameraActive = false;
    private static Vec3 cinematicCameraPos = Vec3.ZERO;
    private static Vec3 cinematicTargetPos = Vec3.ZERO;
    private static float cinematicYaw = 0;
    private static float cinematicPitch = 0;
    private static Vec3 lastMoveInput = Vec3.ZERO;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            handleFlightInput(player, data);
            updateFlightPhysics(player, data);
            updateSuperBoost(player, data);
            updateCinematicCamera(player);
        });
    }

    private static void handleFlightInput(LocalPlayer player, SupermanData data) {
        boolean jumpPressed = Minecraft.getInstance().options.keyJump.isDown();
        boolean sprintPressed = Minecraft.getInstance().options.keySprint.isDown();
        boolean forwardPressed = Minecraft.getInstance().options.keyUp.isDown();
        boolean backPressed = Minecraft.getInstance().options.keyDown.isDown();
        boolean leftPressed = Minecraft.getInstance().options.keyLeft.isDown();
        boolean rightPressed = Minecraft.getInstance().options.keyRight.isDown();
        
        // Check for flight toggle (double-tap jump or dedicated key)
        if (ModKeyBindings.FLIGHT_TOGGLE.consumeClick()) {
            toggleFlight(player, data);
        }
        
        // Check for Super Boost activation
        if (ModKeyBindings.SUPER_BOOST.consumeClick() && currentState == FlightState.FLYING) {
            startSuperBoost(player, data);
        }
        
        // Send flight input to server
        Vec3 moveInput = calculateMoveInput(forwardPressed, backPressed, leftPressed, rightPressed, jumpPressed, sprintPressed);
        lastMoveInput = moveInput;
        ModNetworking.sendToServer(new ClientFlightInputPacket(moveInput, jumpPressed, sprintPressed, currentState));
    }

    private static Vec3 calculateMoveInput(boolean forward, boolean back, boolean left, boolean right, boolean up, boolean down) {
        double x = 0, y = 0, z = 0;
        if (forward) z -= 1;
        if (back) z += 1;
        if (left) x -= 1;
        if (right) x += 1;
        if (up) y += 1;
        if (down) y -= 1;
        return new Vec3(x, y, z).normalize();
    }

    private static void toggleFlight(LocalPlayer player, SupermanData data) {
        if (!data.canFly()) return;
        
        switch (currentState) {
            case GROUNDED -> {
                currentState = FlightState.TAKING_OFF;
                flightTicks = 0;
                player.playSound(ModSounds.FLIGHT_TAKEOFF.get(), 1.0f, 1.0f);
            }
            case FLYING, HOVERING -> {
                currentState = FlightState.LANDING;
                flightTicks = 0;
            }
            case TAKING_OFF -> {
                currentState = FlightState.GROUNDED;
            }
            case LANDING -> {
                currentState = FlightState.FLYING;
            }
        }
    }

    private static void startSuperBoost(LocalPlayer player, SupermanData data) {
        if (!data.canSuperBoost()) return;
        if (currentState != FlightState.FLYING && currentState != FlightState.HOVERING) return;
        
        currentState = FlightState.SUPER_BOOST_CHARGING;
        superBoostPhase = 0;
        superBoostTimer = 0;
        
        // Start charging animation
        data.setSuperBoostCharging(true);
        data.setSuperBoostPhase(0);
        
        player.playSound(ModSounds.SUPER_BOOST_CHARGE.get(), 1.0f, 1.0f);
    }

    private static void updateFlightPhysics(LocalPlayer player, SupermanData data) {
        switch (currentState) {
            case TAKING_OFF -> {
                handleTakeoff(player, data);
            }
            case FLYING -> {
                handleFlying(player, data);
            }
            case HOVERING -> {
                handleHovering(player, data);
            }
            case LANDING -> {
                handleLanding(player, data);
            }
            case SUPER_BOOST_CHARGING -> {
                handleSuperBoostCharging(player, data);
            }
            case SUPER_BOOST_ACTIVE -> {
                handleSuperBoostActive(player, data);
            }
            case SUPER_BOOST_CINEMATIC -> {
                handleSuperBoostCinematic(player, data);
            }
        }
        
        flightTicks++;
    }

    private static void handleTakeoff(LocalPlayer player, SupermanData data) {
        // Upward acceleration for takeoff
        double liftForce = 0.15;
        flightVelocity = flightVelocity.add(0, liftForce, 0);
        
        // Apply velocity
        player.setDeltaMovement(flightVelocity);
        
        // Transition to flying after reaching height
        if (flightTicks > 20 && player.getY() > player.blockPosition().getY() + 2) {
            currentState = FlightState.FLYING;
            flightVelocity = Vec3.ZERO;
        }
    }

    private static void handleFlying(LocalPlayer player, SupermanData data) {
        // Get camera direction
        float yawRad = Mth.DEG_TO_RAD * player.getYRot();
        float pitchRad = Mth.DEG_TO_RAD * -player.getXRot();
        
        Vec3 lookDir = new Vec3(
            -Mth.sin(yawRad) * Mth.cos(pitchRad),
            -Mth.sin(pitchRad),
            Mth.cos(yawRad) * Mth.cos(pitchRad)
        );
        
        // Flight speed based on progression
        double baseSpeed = data.getFlightSpeed();
        double sprintMultiplier = Minecraft.getInstance().options.keySprint.isDown() ? 2.5 : 1.0;
        double speed = baseSpeed * sprintMultiplier;
        
        // Apply movement input
        Vec3 moveInput = getLastMoveInput();
        Vec3 movement = lookDir.scale(moveInput.z * speed)
            .add(new Vec3(-Mth.sin(yawRad + Mth.HALF_PI), 0, Mth.cos(yawRad + Mth.HALF_PI)).scale(moveInput.x * speed))
            .add(0, moveInput.y * speed, 0);
        
        // Smooth acceleration
        flightVelocity = flightVelocity.lerp(movement, 0.1);
        
        // Gravity counteraction (hovering capability)
        if (Minecraft.getInstance().options.keyJump.isDown()) {
            flightVelocity = flightVelocity.add(0, 0.08, 0);
        } else if (Minecraft.getInstance().options.keyShift.isDown()) {
            flightVelocity = flightVelocity.add(0, -0.08, 0);
        } else {
            // Gentle gravity
            flightVelocity = flightVelocity.add(0, -0.01, 0);
        }
        
        // Clamp velocity
        double maxSpeed = speed * 1.5;
        if (flightVelocity.length() > maxSpeed) {
            flightVelocity = flightVelocity.normalize().scale(maxSpeed);
        }
        
        player.setDeltaMovement(flightVelocity);
        
        // Auto-hover when no input
        if (moveInput.length() < 0.1 && flightVelocity.length() < 0.1) {
            currentState = FlightState.HOVERING;
        }
    }

    private static void handleHovering(LocalPlayer player, SupermanData data) {
        // Maintain position with slight bobbing
        flightVelocity = flightVelocity.scale(0.95);
        flightVelocity = flightVelocity.add(0, Mth.sin(flightTicks * 0.05) * 0.01, 0);
        player.setDeltaMovement(flightVelocity);
        
        // Resume flying on input
        if (getLastMoveInput().length() > 0.1) {
            currentState = FlightState.FLYING;
        }
    }

    private static void handleLanding(LocalPlayer player, SupermanData data) {
        // Descend gently
        flightVelocity = flightVelocity.add(0, -0.05, 0);
        flightVelocity = flightVelocity.scale(0.9);
        player.setDeltaMovement(flightVelocity);
        
        // Check if on ground
        if (player.onGround() || flightTicks > 60) {
            currentState = FlightState.GROUNDED;
            flightVelocity = Vec3.ZERO;
            player.playSound(ModSounds.FLIGHT_LANDING.get(), 1.0f, 1.0f);
        }
    }

    private static void handleSuperBoostCharging(LocalPlayer player, SupermanData data) {
        superBoostTimer++;
        
        if (superBoostTimer >= PHASE_DURATIONS[superBoostPhase]) {
            superBoostPhase++;
            superBoostTimer = 0;
            data.setSuperBoostPhase(superBoostPhase);
            
            if (superBoostPhase >= PHASE_DURATIONS.length - 1) {
                // All charging phases complete, activate Super Boost
                activateSuperBoost(player, data);
            }
        }
        
        // Play phase transition sounds
        if (superBoostTimer == 0 && superBoostPhase > 0) {
            player.playSound(ModSounds.SUPER_BOOST_PHASE_TRANSITION.get(), 1.0f, 1.0f);
        }
    }

    private static void activateSuperBoost(LocalPlayer player, SupermanData data) {
        currentState = FlightState.SUPER_BOOST_ACTIVE;
        superBoostPhase = PHASE_DURATIONS.length - 1; // Phase 4 (0-indexed)
        superBoostTimer = 0;
        data.setSuperBoostCharging(false);
        data.setSuperBoostActive(true);
        
        // Phase 4: Sudden acceleration
        float yawRad = Mth.DEG_TO_RAD * player.getYRot();
        float pitchRad = Mth.DEG_TO_RAD * -player.getXRot();
        
        Vec3 boostDir = new Vec3(
            -Mth.sin(yawRad) * Mth.cos(pitchRad),
            -Mth.sin(pitchRad),
            Mth.cos(yawRad) * Mth.cos(pitchRad)
        );
        
        flightVelocity = boostDir.scale(data.getSuperBoostSpeed());
        player.setDeltaMovement(flightVelocity);
        
        // Start cinematic camera (Phase 5)
        startCinematicCamera(player);
        
        player.playSound(ModSounds.SUPER_BOOST_RELEASE.get(), 2.0f, 0.8f);
    }

    private static void startCinematicCamera(LocalPlayer player) {
        currentState = FlightState.SUPER_BOOST_CINEMATIC;
        
        // Position camera behind and slightly above Superman for dramatic view
        float yawRad = Mth.DEG_TO_RAD * player.getYRot();
        float pitchRad = Mth.DEG_TO_RAD * -player.getXRot();
        
        Vec3 lookDir = new Vec3(
            -Mth.sin(yawRad) * Mth.cos(pitchRad),
            -Mth.sin(pitchRad),
            Mth.cos(yawRad) * Mth.cos(pitchRad)
        );
        
        Vec3 rightDir = new Vec3(-Mth.sin(yawRad + Mth.HALF_PI), 0, Mth.cos(yawRad + Mth.HALF_PI));
        
        Vec3 cameraPos = player.position().add(lookDir.scale(-10)).add(0, 4, 0).add(rightDir.scale(3));
        Vec3 targetPos = player.position().add(lookDir.scale(5)).add(0, 1.6, 0);
        
        // Start the cinematic camera system (2 seconds = 40 ticks)
        CinematicCamera.startCinematic(cameraPos, targetPos, player.getYRot() + 180, 15, CINEMATIC_DURATION);
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setSuperBoostCinematic(true);
        });
    }

    private static void handleSuperBoostActive(LocalPlayer player, SupermanData data) {
        // Maintain boost velocity
        player.setDeltaMovement(flightVelocity);
        
        // Particle effects
        spawnBoostParticles(player);
    }

    private static void handleSuperBoostCinematic(LocalPlayer player, SupermanData data) {
        // Cinematic camera is handled by CinematicCamera class
        // Just check if it's done
        if (!CinematicCamera.isActive()) {
            endCinematicCamera(player, data);
        }
    }

    private static void endCinematicCamera(LocalPlayer player, SupermanData data) {
        CinematicCamera.endCinematic(player);
        currentState = FlightState.FLYING;
        data.setSuperBoostActive(false);
        data.setSuperBoostPhase(0);
        data.setSuperBoostCinematic(false);
    }

    private static void updateSuperBoost(LocalPlayer player, SupermanData data) {
        // Handled in updateFlightPhysics
    }

    private static void updateCinematicCamera(LocalPlayer player) {
        // Handled by CinematicCamera class via events
    }

    // Server-side flight input handling
    public static void handleFlightInput(ServerPlayer player, ClientFlightInputPacket packet) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            // Update flight state on server
            data.setFlightYaw(packet.yaw);
            data.setFlightPitch(packet.pitch);
            // Server-side physics would go here
        });
    }

    private static void spawnBoostParticles(LocalPlayer player) {
        // Spawn speed lines, energy particles, etc.
        Level level = player.level();
        for (int i = 0; i < 5; i++) {
            double offsetX = (Math.random() - 0.5) * 2;
            double offsetY = (Math.random() - 0.5) * 2;
            double offsetZ = (Math.random() - 0.5) * 2;
            level.addParticle(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK,
                player.getX() + offsetX, player.getY() + offsetY, player.getZ() + offsetZ,
                -flightVelocity.x * 0.1, -flightVelocity.y * 0.1, -flightVelocity.z * 0.1);
        }
    }

    private static Vec3 getLastMoveInput() {
        return lastMoveInput;
    }

    public static FlightState getCurrentState() {
        return currentState;
    }

    public static boolean isCinematicCameraActive() {
        return cinematicCameraActive;
    }

    public static Vec3 getCinematicCameraPos() {
        return cinematicCameraPos;
    }

    public static Vec3 getCinematicTargetPos() {
        return cinematicTargetPos;
    }

    public static float getCinematicYaw() {
        return cinematicYaw;
    }

    public static float getCinematicPitch() {
        return cinematicPitch;
    }

    public static int getSuperBoostPhase() {
        return superBoostPhase;
    }

    public static float getSuperBoostChargeProgress() {
        if (superBoostPhase >= PHASE_DURATIONS.length - 1) return 1.0f;
        return (float) superBoostTimer / PHASE_DURATIONS[superBoostPhase];
    }
}