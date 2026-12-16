package com.madaxi.superman.client;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.flight.FlightController;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
@OnlyIn(Dist.CLIENT)
public class CinematicCamera {
    private static boolean active = false;
    private static int timer = 0;
    private static int duration = 0;
    private static Vec3 cameraPos = Vec3.ZERO;
    private static Vec3 targetPos = Vec3.ZERO;
    private static float yaw = 0;
    private static float pitch = 0;
    private static float startYaw = 0;
    private static float startPitch = 0;
    private static Vec3 startPos = Vec3.ZERO;
    private static boolean wasThirdPerson = false;
    private static boolean smoothReturn = true;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        if (active) {
            timer++;
            player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                data.setInCinematic(true);
                data.setCinematicTimer(timer);
            });

            if (timer >= duration) {
                endCinematic(player);
            }
        }
    }

    @SubscribeEvent
    public static void onViewport(ViewportEvent.ComputeCameraAngles event) {
        if (active && event.getCamera() instanceof LocalPlayer player) {
            float progress = (float) timer / duration;
            float smoothProgress = Mth.sin(progress * Mth.HALF_PI); // Ease in

            // Interpolate camera position
            Vec3 currentPos = cameraPos.lerp(targetPos.add(0, 1.6, 0), smoothProgress * 0.3);
            Vec3 playerPos = player.position().add(0, 1.6, 0);

            // Calculate angles to look at player
            Vec3 lookDir = playerPos.subtract(currentPos).normalize();
            float targetYaw = (float) (Math.atan2(lookDir.z, lookDir.x) * Mth.RAD_TO_DEG) - 90;
            float targetPitch = (float) (-Math.asin(lookDir.y) * Mth.RAD_TO_DEG);

            // Smooth interpolation
            float currentYaw = Mth.lerp(smoothProgress, startYaw, targetYaw);
            float currentPitch = Mth.lerp(smoothProgress, startPitch, targetPitch);

            event.setYaw(currentYaw);
            event.setPitch(currentPitch);
        }
    }

    @SubscribeEvent
    public static void onViewportPosition(ViewportEvent.ComputeCameraPosition event) {
        if (active && event.getCamera() instanceof LocalPlayer player) {
            float progress = (float) timer / duration;
            float smoothProgress = Mth.sin(progress * Mth.HALF_PI);

            Vec3 interpolatedPos = startPos.lerp(cameraPos, smoothProgress);
            event.setPosition(interpolatedPos);
        }
    }

    public static void startCinematic(Vec3 cameraPos, Vec3 targetPos, float yaw, float pitch, int durationTicks) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        CinematicCamera.cameraPos = cameraPos;
        CinematicCamera.targetPos = targetPos;
        CinematicCamera.yaw = yaw;
        CinematicCamera.pitch = pitch;
        CinematicCamera.duration = durationTicks;
        CinematicCamera.timer = 0;
        CinematicCamera.active = true;
        CinematicCamera.smoothReturn = true;

        // Store initial camera state
        CinematicCamera.startYaw = player.getYRot();
        CinematicCamera.startPitch = player.getXRot();
        CinematicCamera.startPos = player.getEyePosition();
        CinematicCamera.wasThirdPerson = mc.options.getCameraType().isThirdPerson();

        // Force third person for cinematic
        if (!CinematicCamera.wasThirdPerson) {
            mc.options.setCameraType(net.minecraft.client.Options.CameraType.THIRD_PERSON_BACK);
        }

        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setInCinematic(true);
            data.setCurrentCinematic("super_boost");
        });
    }

    public static void endCinematic(LocalPlayer player) {
        active = false;
        timer = 0;

        Minecraft mc = Minecraft.getInstance();

        // Restore camera
        if (!wasThirdPerson) {
            mc.options.setCameraType(net.minecraft.client.Options.CameraType.FIRST_PERSON);
        }

        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setInCinematic(false);
            data.setCinematicTimer(0);
            data.setCurrentCinematic("");
            data.setSuperBoostCinematic(false);
        });
    }

    public static boolean isActive() {
        return active;
    }

    public static int getTimer() {
        return timer;
    }

    public static int getDuration() {
        return duration;
    }

    public static float getProgress() {
        return duration > 0 ? (float) timer / duration : 0;
    }
}