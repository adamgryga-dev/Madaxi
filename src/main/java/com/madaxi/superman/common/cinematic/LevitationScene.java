package com.madaxi.superman.common.cinematic;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.entity.npc.JonathanKent;
import com.madaxi.superman.common.entity.npc.MarthaKent;
import com.madaxi.superman.init.ModEntities;
import com.madaxi.superman.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;
import java.util.UUID;

public class LevitationScene {
    public enum SceneState {
        INACTIVE,
        WAITING_FOR_NIGHT,
        LEVITATING,
        PARENTS_ENTERING,
        PARENTS_REACTING,
        SCENE_COMPLETE
    }

    private static final EntityDataAccessor<Integer> LEVITATION_STAGE = 
            net.minecraft.network.syncher.EntityDataAccessor.createId(LivingEntity.class, net.minecraft.network.syncher.EntityDataSerializers.INT);
    
    private SceneState state = SceneState.INACTIVE;
    private int sceneTimer = 0;
    private UUID playerUUID;
    private BlockPos bedPosition;
    private Vec3 initialPlayerPos;
    private float initialYaw;
    private float initialPitch;
    private JonathanKent jonathan;
    private MarthaKent martha;
    private boolean parentsSpawned = false;
    private boolean parentsEntered = false;
    private boolean parentsReacted = false;

    public void startScene(Player player) {
        if (state != SceneState.INACTIVE) return;
        
        this.playerUUID = player.getUUID();
        this.bedPosition = player.blockPosition();
        this.initialPlayerPos = player.position();
        this.initialYaw = player.getYRot();
        this.initialPitch = player.getXRot();
        this.state = SceneState.WAITING_FOR_NIGHT;
        this.sceneTimer = 0;
        
        // Check if it's night, if not wait
        Level level = player.level();
        if (level.isNight()) {
            beginLevitation(player);
        }
    }

    private void beginLevitation(Player player) {
        this.state = SceneState.LEVITATING;
        this.sceneTimer = 0;
        
        // Set player to lying down pose and start levitation
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setLevitating(true);
            data.setLevitationHeight(0.0f);
        });
        
        // Play levitation sound
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), 
                ModSounds.LEVITATION_START.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
    }

    public void tick(ServerPlayer player) {
        if (state == SceneState.INACTIVE) return;
        
        sceneTimer++;
        Level level = player.level();
        
        switch (state) {
            case WAITING_FOR_NIGHT -> {
                if (level.isNight()) {
                    beginLevitation(player);
                }
            }
            case LEVITATING -> {
                handleLevitation(player);
            }
            case PARENTS_ENTERING -> {
                handleParentsEntering(player);
            }
            case PARENTS_REACTING -> {
                handleParentsReacting(player);
            }
            case SCENE_COMPLETE -> {
                completeScene(player);
            }
        }
    }

    private void handleLevitation(ServerPlayer player) {
        // Gradual levitation over ~5 seconds (100 ticks)
        float progress = Math.min(sceneTimer / 100.0f, 1.0f);
        float height = progress * 2.0f; // Levitate 2 blocks up
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setLevitationHeight(height);
        });
        
        // Keep player in lying position (horizontal)
        // This would be handled by the animation system
        
        if (sceneTimer >= 100) {
            // Levitation complete, spawn parents
            state = SceneState.PARENTS_ENTERING;
            sceneTimer = 0;
            spawnParents(player);
        }
    }

    private void spawnParents(ServerPlayer player) {
        if (parentsSpawned) return;
        
        ServerLevel serverLevel = player.serverLevel();
        BlockPos spawnPos = bedPosition.offset(-3, 0, -3); // Near the door
        
        jonathan = ModEntities.JONATHAN_KENT.get().create(serverLevel);
        martha = ModEntities.MARTHA_KENT.get().create(serverLevel);
        
        if (jonathan != null) {
            jonathan.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 180, 0);
            serverLevel.addFreshEntityWithPassengers(jonathan);
        }
        if (martha != null) {
            martha.moveTo(spawnPos.getX() + 2.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 180, 0);
            serverLevel.addFreshEntityWithPassengers(martha);
        }
        
        parentsSpawned = true;
        
        // Make them walk to the bed
        if (jonathan != null) {
            jonathan.getNavigation().moveTo(bedPosition.getX() + 0.5, bedPosition.getY(), bedPosition.getZ() + 0.5, 1.0);
        }
        if (martha != null) {
            martha.getNavigation().moveTo(bedPosition.getX() + 0.5, bedPosition.getY(), bedPosition.getZ() + 2.5, 1.0);
        }
    }

    private void handleParentsEntering(ServerPlayer player) {
        if (!parentsEntered && jonathan != null && martha != null) {
            // Check if parents reached the bed
            double jonathanDist = jonathan.distanceToSqr(player.getX(), player.getY(), player.getZ());
            double marthaDist = martha.distanceToSqr(player.getX(), player.getY(), player.getZ());
            
            if (jonathanDist < 4.0 && marthaDist < 4.0) {
                parentsEntered = true;
                sceneTimer = 0;
                state = SceneState.PARENTS_REACTING;
                
                // Trigger reaction animations and dialogue
                jonathan.onWitnessLevitation(player.position());
                martha.onWitnessLevitation(player.position());
            }
        }
    }

    private void handleParentsReacting(ServerPlayer player) {
        if (!parentsReacted && sceneTimer > 60) { // 3 seconds of reaction
            parentsReacted = true;
            state = SceneState.SCENE_COMPLETE;
        }
    }

    private void completeScene(ServerPlayer player) {
        // End levitation
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setLevitating(false);
            data.setLevitationHeight(0.0f);
        });
        
        // Gently lower player back to bed
        player.teleportTo(initialPlayerPos.x, initialPlayerPos.y, initialPlayerPos.z);
        player.setYRot(initialYaw);
        player.setXRot(initialPitch);
        
        // Mark origin story progress
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setOriginStoryProgress(3); // Levitation scene complete
        });
        
        // Play completion sound
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.LEVITATION_END.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
        
        state = SceneState.INACTIVE;
        sceneTimer = 0;
        parentsSpawned = false;
        parentsEntered = false;
        parentsReacted = false;
        jonathan = null;
        martha = null;
    }

    public SceneState getState() {
        return state;
    }

    public boolean isActive() {
        return state != SceneState.INACTIVE;
    }

    public void save(CompoundTag tag) {
        tag.putInt("LevitationSceneState", state.ordinal());
        tag.putInt("SceneTimer", sceneTimer);
        if (playerUUID != null) {
            tag.putUUID("PlayerUUID", playerUUID);
        }
        tag.putLong("BedPosition", bedPosition.asLong());
        tag.putBoolean("ParentsSpawned", parentsSpawned);
        tag.putBoolean("ParentsEntered", parentsEntered);
        tag.putBoolean("ParentsReacted", parentsReacted);
    }

    public void load(CompoundTag tag) {
        state = SceneState.values()[tag.getInt("LevitationSceneState")];
        sceneTimer = tag.getInt("SceneTimer");
        if (tag.hasUUID("PlayerUUID")) {
            playerUUID = tag.getUUID("PlayerUUID");
        }
        bedPosition = BlockPos.of(tag.getLong("BedPosition"));
        parentsSpawned = tag.getBoolean("ParentsSpawned");
        parentsEntered = tag.getBoolean("ParentsEntered");
        parentsReacted = tag.getBoolean("ParentsReacted");
    }
}