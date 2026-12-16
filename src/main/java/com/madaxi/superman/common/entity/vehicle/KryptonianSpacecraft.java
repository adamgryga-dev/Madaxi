package com.madaxi.superman.common.entity.vehicle;

import com.madaxi.superman.init.ModBlocks;
import com.madaxi.superman.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class KryptonianSpacecraft extends Entity {
    private static final EntityDataAccessor<Boolean> EMERGED = SynchedEntityData.defineId(KryptonianSpacecraft.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> ACTIVATED = SynchedEntityData.defineId(KryptonianSpacecraft.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> EMERGENCE_STAGE = SynchedEntityData.defineId(KryptonianSpacecraft.class, EntityDataSerializers.INT);

    private int emergenceTimer = 0;
    private static final int MAX_EMERGENCE_TIME = 200; // 10 seconds

    public KryptonianSpacecraft(EntityType<? extends Entity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(EMERGED, false);
        this.entityData.define(ACTIVATED, false);
        this.entityData.define(EMERGENCE_STAGE, 0);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        this.entityData.set(EMERGED, compound.getBoolean("Emerged"));
        this.entityData.set(ACTIVATED, compound.getBoolean("Activated"));
        this.entityData.set(EMERGENCE_STAGE, compound.getInt("EmergenceStage"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        compound.putBoolean("Emerged", this.entityData.get(EMERGED));
        compound.putBoolean("Activated", this.entityData.get(ACTIVATED));
        compound.putInt("EmergenceStage", this.entityData.get(EMERGENCE_STAGE));
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide() && !this.entityData.get(ACTIVATED)) {
            // Check if player is holding/right-clicking the activation crystal
            if (player.getMainHandItem().is(ModBlocks.KRYPTON_ACTIVATION_CRYSTAL.get().asItem()) ||
                    player.getOffhandItem().is(ModBlocks.KRYPTON_ACTIVATION_CRYSTAL.get().asItem())) {
                activateSpacecraft(player);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    public void activateSpacecraft(Player player) {
        this.entityData.set(ACTIVATED, true);
        this.emergenceTimer = 0;
        // Send cinematic packet to player
        // ModNetworking.sendToPlayer(new ClientSpacecraftEmergencePacket(this.getId(), true), (ServerPlayer) player);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.entityData.get(ACTIVATED) && !this.entityData.get(EMERGED)) {
            emergenceTimer++;
            int stage = (int) ((float) emergenceTimer / MAX_EMERGENCE_TIME * 5);
            this.entityData.set(EMERGENCE_STAGE, Math.min(stage, 5));

            if (emergenceTimer >= MAX_EMERGENCE_TIME) {
                this.entityData.set(EMERGED, true);
                this.entityData.set(EMERGENCE_STAGE, 5);
                emergeSpacecraft();
            }
        }
    }

    private void emergeSpacecraft() {
        // The spacecraft rises from beneath the barn
        // This would involve moving blocks or spawning a large entity
        // For now, mark as emerged and enable teleportation functionality
        if (!this.level().isClientSide()) {
            // Enable the spacecraft as a teleporter to Krypton
            // This could be a block entity that acts as a portal
        }
    }

    public boolean isEmerged() {
        return this.entityData.get(EMERGED);
    }

    public boolean isActivated() {
        return this.entityData.get(ACTIVATED);
    }

    public int getEmergenceStage() {
        return this.entityData.get(EMERGENCE_STAGE);
    }

    public void teleportToKrypton(Player player) {
        if (this.entityData.get(EMERGED) && !this.level().isClientSide()) {
            // Teleport player to Krypton dimension
            var kryptonLevel = this.level().getServer().getLevel(com.madaxi.superman.common.world.dimension.KryptonDimension.KRYPTON_LEVEL_KEY);
            if (kryptonLevel != null) {
                player.changeDimension(kryptonLevel, teleporter -> {
                    teleporter.placeEntity(player, new Vec3(0, 100, 0), player.getYRot(), player.getXRot());
                });
            }
        }
    }

    @Override
    public AABB getBoundingBox() {
        return new AABB(this.blockPosition()).inflate(10, 20, 10);
    }
}