package com.madaxi.superman.common.origin;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import com.madaxi.superman.common.cinematic.LevitationScene;
import com.madaxi.superman.common.entity.npc.JonathanKent;
import com.madaxi.superman.common.entity.npc.MarthaKent;
import com.madaxi.superman.common.entity.vehicle.KryptonianSpacecraft;
import com.madaxi.superman.common.world.structure.FirstFlightRavine;
import com.madaxi.superman.common.world.structure.KentFarmStructure;
import com.madaxi.superman.init.ModEntities;
import com.madaxi.superman.init.ModNetworking;
import com.madaxi.superman.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class OriginStoryManager {
    private static final Map<UUID, OriginStoryManager> playerManagers = new HashMap<>();
    
    private final UUID playerUUID;
    private SupermanData.OriginStage currentStage;
    private int stageProgress;
    private int globalTimer;
    private boolean stageInitialized;
    
    // Stage-specific data
    private KryptonianSpacecraft spacecraft;
    private BlockPos kentFarmPos;
    private BlockPos ravineStartPos;
    private LevitationScene levitationScene;
    private JonathanKent jonathan;
    private MarthaKent martha;
    
    // Spacecraft journey
    private int spacecraftPhase = 0;
    private int spacecraftTimer = 0;
    private Vec3 spacecraftStartPos;
    private Vec3 spacecraftTargetPos;
    
    public OriginStoryManager(UUID playerUUID) {
        this.playerUUID = playerUUID;
        this.currentStage = SupermanData.OriginStage.KRYPTON_START;
        this.stageProgress = 0;
        this.globalTimer = 0;
        this.stageInitialized = false;
        this.levitationScene = new LevitationScene();
    }
    
    public static OriginStoryManager getOrCreate(ServerPlayer player) {
        return playerManagers.computeIfAbsent(player.getUUID(), OriginStoryManager::new);
    }
    
    public static OriginStoryManager get(ServerPlayer player) {
        return playerManagers.get(player.getUUID());
    }
    
    public void tick(ServerPlayer player) {
        globalTimer++;
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            currentStage = data.getCurrentStage();
            stageProgress = data.getOriginProgress();
        });
        
        if (!stageInitialized) {
            initializeStage(player);
            stageInitialized = true;
        }
        
        // Tick current stage
        switch (currentStage) {
            case KRYPTON_START -> tickKryptonStart(player);
            case KRYPTON_DESTRUCTION -> tickKryptonDestruction(player);
            case SPACECRAFT_TRAVEL -> tickSpacecraftTravel(player);
            case KENT_FARM_ARRIVAL -> tickKentFarmArrival(player);
            case CHILDHOOD_POWERS -> tickChildhoodPowers(player);
            case NIGHT_LEVITATION -> tickNightLevitation(player);
            case FIRST_FLIGHT_RAVINE -> tickFirstFlightRavine(player);
            case FORTRESS_DISCOVERY -> tickFortressDiscovery(player);
            case METROPOLIS_ARRIVAL -> tickMetropolisArrival(player);
            case COMPLETE -> {} // Done
        }
        
        // Always tick levitation scene if active
        if (levitationScene.isActive()) {
            levitationScene.tick(player);
        }
    }
    
    private void initializeStage(ServerPlayer player) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            switch (currentStage) {
                case KRYPTON_START -> {
                    // Player starts on Krypton
                    data.setOriginProgress(0);
                    // Teleport to Krypton dimension
                    teleportToKrypton(player);
                }
                case KRYPTON_DESTRUCTION -> {
                    data.setOriginProgress(10);
                    startKryptonDestructionSequence(player);
                }
                case SPACECRAFT_TRAVEL -> {
                    data.setOriginProgress(20);
                    startSpacecraftJourney(player);
                }
                case KENT_FARM_ARRIVAL -> {
                    data.setOriginProgress(30);
                    arriveAtKentFarm(player);
                }
                case CHILDHOOD_POWERS -> {
                    data.setOriginProgress(40);
                    unlockChildhoodPowers(player);
                }
                case NIGHT_LEVITATION -> {
                    data.setOriginProgress(50);
                    startNightLevitation(player);
                }
                case FIRST_FLIGHT_RAVINE -> {
                    data.setOriginProgress(60);
                    startFirstFlightRavine(player);
                }
                case FORTRESS_DISCOVERY -> {
                    data.setOriginProgress(70);
                    discoverFortress(player);
                }
                case METROPOLIS_ARRIVAL -> {
                    data.setOriginProgress(80);
                    arriveAtMetropolis(player);
                }
                case COMPLETE -> {
                    data.setOriginProgress(100);
                    data.setOriginComplete(true);
                }
            }
        });
    }
    
    // ===== KRYPTON START =====
    private void tickKryptonStart(ServerPlayer player) {
        // Player explores Krypton, interacts with Jor-El and Lara
        // Progress when player reaches spacecraft or triggers destruction
        if (stageProgress >= 100) {
            advanceStage(player, SupermanData.OriginStage.KRYPTON_DESTRUCTION);
        }
    }
    
    private void teleportToKrypton(ServerPlayer player) {
        // Teleport to Krypton dimension at Jor-El's lab
        ServerLevel kryptonLevel = player.getServer().getLevel(com.madaxi.superman.common.world.dimension.KryptonDimension.KRYPTON_LEVEL_KEY);
        if (kryptonLevel != null) {
            player.teleportTo(kryptonLevel, 0, 100, 0, 0, 0);
            player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                data.setOnKrypton(true);
                data.setInSpace(false);
            });
        }
    }
    
    // ===== KRYPTON DESTRUCTION =====
    private void startKryptonDestructionSequence(ServerPlayer player) {
        // Cinematic: ground shaking, red sky, earthquakes
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setSeenKryptonDestruction(true);
            data.setInCinematic(true);
            data.setCurrentCinematic("krypton_destruction");
        });
        
        // Play destruction sounds
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.KRYPTON_AMBIENT.get(), SoundSource.PLAYERS, 2.0f, 0.5f);
        
        // Spawn spacecraft for escape
        ServerLevel level = player.serverLevel();
        spacecraft = ModEntities.KRYPTONIAN_SPACECRAFT.get().create(level);
        if (spacecraft != null) {
            spacecraft.moveTo(player.getX(), player.getY() + 5, player.getZ(), player.getYRot(), 0);
            level.addFreshEntityWithPassengers(spacecraft);
        }
    }
    
    private void tickKryptonDestruction(ServerPlayer player) {
        // Wait for player to enter spacecraft or auto-enter after timer
        if (spacecraft != null && spacecraft.distanceToSqr(player) < 25) {
            // Player near spacecraft - board it
            player.startRiding(spacecraft);
            advanceStage(player, SupermanData.OriginStage.SPACECRAFT_TRAVEL);
        } else if (globalTimer > 600) { // 30 seconds max
            // Force board
            if (spacecraft != null) {
                player.startRiding(spacecraft);
            }
            advanceStage(player, SupermanData.OriginStage.SPACECRAFT_TRAVEL);
        }
    }
    
    // ===== SPACECRAFT TRAVEL =====
    private void startSpacecraftJourney(ServerPlayer player) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setInSpace(true);
            data.setOnKrypton(false);
            data.setInCinematic(true);
            data.setCurrentCinematic("spacecraft_travel");
        });
        
        spacecraftPhase = 0;
        spacecraftTimer = 0;
        spacecraftStartPos = player.position();
        // Target: Earth (Kent Farm area in Overworld)
        spacecraftTargetPos = new Vec3(0, 100, 0); // Will be adjusted to actual Kent Farm
        
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.SPACECRAFT_LAUNCH.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
    }
    
    private void tickSpacecraftTravel(ServerPlayer player) {
        spacecraftTimer++;
        
        // Cinematic phases
        switch (spacecraftPhase) {
            case 0 -> { // Launch from Krypton
                if (spacecraftTimer > 100) { // 5 seconds
                    spacecraftPhase = 1;
                    spacecraftTimer = 0;
                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            ModSounds.SPACECRAFT_TRAVEL.get(), SoundSource.PLAYERS, 0.5f, 1.0f);
                }
            }
            case 1 -> { // Space travel - show stars, planets
                if (spacecraftTimer > 200) { // 10 seconds
                    spacecraftPhase = 2;
                    spacecraftTimer = 0;
                }
            }
            case 2 -> { // Atmospheric entry
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                        ModSounds.REENTRY.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
                if (spacecraftTimer > 100) {
                    spacecraftPhase = 3;
                    spacecraftTimer = 0;
                }
            }
            case 3 -> { // Landing near Kent Farm
                landAtKentFarm(player);
                advanceStage(player, SupermanData.OriginStage.KENT_FARM_ARRIVAL);
            }
        }
    }
    
    private void landAtKentFarm(ServerPlayer player) {
        // Find or generate Kent Farm
        ServerLevel overworld = player.getServer().getLevel(Level.OVERWORLD);
        if (overworld != null) {
            kentFarmPos = KentFarmStructure.findOrGenerateKentFarm(overworld, player.blockPosition());
            
            // Teleport player to Kent Farm
            player.stopRiding();
            player.teleportTo(overworld, kentFarmPos.getX() + 0.5, kentFarmPos.getY() + 2, kentFarmPos.getZ() + 0.5, 0, 0);
            
            // Spawn spacecraft under barn
            spawnSpacecraftUnderBarn(overworld);
        }
    }
    
    private void spawnSpacecraftUnderBarn(ServerLevel level) {
        if (kentFarmPos != null) {
            BlockPos barnPos = kentFarmPos.offset(0, 0, 15); // Barn position relative to farmhouse
            BlockPos spacecraftPos = barnPos.below(5); // Under the barn
            
            spacecraft = ModEntities.KRYPTONIAN_SPACECRAFT.get().create(level);
            if (spacecraft != null) {
                spacecraft.moveTo(spacecraftPos.getX() + 0.5, spacecraftPos.getY() + 1, spacecraftPos.getZ() + 0.5, 0, 0);
                level.addFreshEntityWithPassengers(spacecraft);
            }
        }
    }
    
    // ===== KENT FARM ARRIVAL =====
    private void arriveAtKentFarm(ServerPlayer player) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setInCinematic(false);
            data.setCurrentCinematic("");
        });
        
        // Spawn Jonathan and Martha Kent
        spawnKents(player);
        
        // Give initial dialogue
        player.sendSystemMessage(Component.translatable("superman.origin.kent_farm_arrival"));
    }
    
    private void spawnKents(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        if (kentFarmPos != null) {
            BlockPos spawnPos = kentFarmPos.offset(-3, 0, -3);
            
            jonathan = ModEntities.JONATHAN_KENT.get().create(level);
            martha = ModEntities.MARTHA_KENT.get().create(level);
            
            if (jonathan != null) {
                jonathan.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 180, 0);
                level.addFreshEntityWithPassengers(jonathan);
            }
            if (martha != null) {
                martha.moveTo(spawnPos.getX() + 2.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 180, 0);
                level.addFreshEntityWithPassengers(martha);
            }
        }
    }
    
    private void tickKentFarmArrival(ServerPlayer player) {
        // Player interacts with Kents, explores farm, finds spacecraft under barn
        // Progress when player interacts with spacecraft crystal
        if (stageProgress >= 100) {
            advanceStage(player, SupermanData.OriginStage.CHILDHOOD_POWERS);
        }
    }
    
    // ===== CHILDHOOD POWERS =====
    private void unlockChildhoodPowers(ServerPlayer player) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            // Unlock basic powers gradually
            data.unlockPower(SupermanData.PowerType.SUPER_STRENGTH);
            data.setPowerLevel(SupermanData.PowerType.SUPER_STRENGTH, 1);
            data.unlockPower(SupermanData.PowerType.SUPER_HEARING);
            data.setPowerLevel(SupermanData.PowerType.SUPER_HEARING, 1);
            data.unlockPower(SupermanData.PowerType.X_RAY_VISION);
            data.setPowerLevel(SupermanData.PowerType.X_RAY_VISION, 1);
        });
        
        player.sendSystemMessage(Component.translatable("superman.origin.powers_awakening"));
    }
    
    private void tickChildhoodPowers(ServerPlayer player) {
        // Player practices powers, does chores around farm
        // Progress when night comes and player goes to bed
        if (player.level().isNight() && isPlayerInBed(player)) {
            advanceStage(player, SupermanData.OriginStage.NIGHT_LEVITATION);
        }
    }
    
    private boolean isPlayerInBed(ServerPlayer player) {
        // Check if player is sleeping or in bed position
        return player.isSleeping() || (player.getVehicle() != null && player.getVehicle() instanceof net.minecraft.world.entity.Entity);
    }
    
    // ===== NIGHT LEVITATION =====
    private void startNightLevitation(ServerPlayer player) {
        levitationScene.startScene(player);
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setExperiencedLevitation(true);
        });
    }
    
    private void tickNightLevitation(ServerPlayer player) {
        if (levitationScene.getState() == LevitationScene.SceneState.SCENE_COMPLETE) {
            advanceStage(player, SupermanData.OriginStage.FIRST_FLIGHT_RAVINE);
        }
    }
    
    // ===== FIRST FLIGHT RAVINE =====
    private void startFirstFlightRavine(ServerPlayer player) {
        // Generate ravine near Kent Farm
        ServerLevel level = player.serverLevel();
        if (kentFarmPos != null) {
            ravineStartPos = FirstFlightRavine.findRavineStart(level, kentFarmPos);
            FirstFlightRavine.generateRavine(level, ravineStartPos, level.random);
        }
        
        // Teleport player to top of ravine
        if (ravineStartPos != null) {
            player.teleportTo(level, ravineStartPos.getX() + 0.5, ravineStartPos.getY() + 50, ravineStartPos.getZ() + 0.5, 0, 0);
        }
        
        // Unlock flight
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.unlockPower(SupermanData.PowerType.FLIGHT);
            data.setPowerLevel(SupermanData.PowerType.FLIGHT, 1);
            data.setCanFly(true);
        });
        
        player.sendSystemMessage(Component.translatable("superman.origin.first_flight_begin"));
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.RAVINE_WIND.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
    }
    
    private void tickFirstFlightRavine(ServerPlayer player) {
        // Player falls through ravine, learns to fly
        // Progress when player reaches bottom and catches themselves
        if (player.getCapability(SupermanCapabilities.SUPERMAN_DATA).map(d -> d.hasCompletedFirstFlight()).orElse(false)) {
            advanceStage(player, SupermanData.OriginStage.FORTRESS_DISCOVERY);
        }
    }
    
    // ===== FORTRESS DISCOVERY =====
    private void discoverFortress(ServerPlayer player) {
        player.sendSystemMessage(Component.translatable("superman.origin.fortress_discovery"));
        // Fortress discovery logic would go here
        // For now, advance after some time
    }
    
    private void tickFortressDiscovery(ServerPlayer player) {
        if (stageProgress >= 100) {
            advanceStage(player, SupermanData.OriginStage.METROPOLIS_ARRIVAL);
        }
    }
    
    // ===== METROPOLIS ARRIVAL =====
    private void arriveAtMetropolis(ServerPlayer player) {
        player.sendSystemMessage(Component.translatable("superman.origin.metropolis_arrival"));
        // Metropolis arrival logic
    }
    
    private void tickMetropolisArrival(ServerPlayer player) {
        if (stageProgress >= 100) {
            advanceStage(player, SupermanData.OriginStage.COMPLETE);
        }
    }
    
    // ===== HELPER METHODS =====
    private void advanceStage(ServerPlayer player, SupermanData.OriginStage newStage) {
        currentStage = newStage;
        stageProgress = 0;
        stageInitialized = false;
        globalTimer = 0;
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setCurrentStage(newStage);
            data.setOriginProgress(0);
        });
        
        // Sync to client
        ModNetworking.sendToClient(
            new com.madaxi.superman.common.network.ServerOriginStoryPacket(newStage, 0, false),
            player
        );
    }
    
    public void setStageProgress(int progress) {
        this.stageProgress = progress;
    }
    
    public void completeFirstFlight() {
        // Called when player successfully catches themselves in ravine
    }
    
    public void save(CompoundTag tag) {
        tag.putUUID("PlayerUUID", playerUUID);
        tag.putString("CurrentStage", currentStage.name());
        tag.putInt("StageProgress", stageProgress);
        tag.putInt("GlobalTimer", globalTimer);
        tag.putBoolean("StageInitialized", stageInitialized);
        tag.putInt("SpacecraftPhase", spacecraftPhase);
        tag.putInt("SpacecraftTimer", spacecraftTimer);
        if (kentFarmPos != null) tag.putLong("KentFarmPos", kentFarmPos.asLong());
        if (ravineStartPos != null) tag.putLong("RavineStartPos", ravineStartPos.asLong());
        if (spacecraftStartPos != null) {
            tag.putDouble("SpacecraftStartX", spacecraftStartPos.x);
            tag.putDouble("SpacecraftStartY", spacecraftStartPos.y);
            tag.putDouble("SpacecraftStartZ", spacecraftStartPos.z);
        }
        if (spacecraftTargetPos != null) {
            tag.putDouble("SpacecraftTargetX", spacecraftTargetPos.x);
            tag.putDouble("SpacecraftTargetY", spacecraftTargetPos.y);
            tag.putDouble("SpacecraftTargetZ", spacecraftTargetPos.z);
        }
        if (levitationScene != null) {
            CompoundTag levTag = new CompoundTag();
            levitationScene.save(levTag);
            tag.put("LevitationScene", levTag);
        }
    }
    
    public void load(CompoundTag tag) {
        if (tag.hasUUID("PlayerUUID")) playerUUID = tag.getUUID("PlayerUUID");
        currentStage = SupermanData.OriginStage.valueOf(tag.getString("CurrentStage"));
        stageProgress = tag.getInt("StageProgress");
        globalTimer = tag.getInt("GlobalTimer");
        stageInitialized = tag.getBoolean("StageInitialized");
        spacecraftPhase = tag.getInt("SpacecraftPhase");
        spacecraftTimer = tag.getInt("SpacecraftTimer");
        if (tag.contains("KentFarmPos")) kentFarmPos = BlockPos.of(tag.getLong("KentFarmPos"));
        if (tag.contains("RavineStartPos")) ravineStartPos = BlockPos.of(tag.getLong("RavineStartPos"));
        if (tag.contains("SpacecraftStartX")) {
            spacecraftStartPos = new Vec3(
                tag.getDouble("SpacecraftStartX"),
                tag.getDouble("SpacecraftStartY"),
                tag.getDouble("SpacecraftStartZ")
            );
        }
        if (tag.contains("SpacecraftTargetX")) {
            spacecraftTargetPos = new Vec3(
                tag.getDouble("SpacecraftTargetX"),
                tag.getDouble("SpacecraftTargetY"),
                tag.getDouble("SpacecraftTargetZ")
            );
        }
        if (tag.contains("LevitationScene")) {
            levitationScene.load(tag.getCompound("LevitationScene"));
        }
    }
    
    // Event handlers
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.player instanceof ServerPlayer player && event.phase == TickEvent.Phase.END) {
            OriginStoryManager manager = get(player);
            if (manager != null) {
                manager.tick(player);
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            getOrCreate(player);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLeave(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            OriginStoryManager manager = get(player);
            if (manager != null) {
                // Save manager data
            }
            playerManagers.remove(player.getUUID());
        }
    }
}