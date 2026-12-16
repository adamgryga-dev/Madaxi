package com.madaxi.superman.common.entity.npc;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class HeatVisionBeam extends AbstractArrow {
    private int lifeTicks = 0;
    private static final int MAX_LIFE = 100;
    private LivingEntity owner;

    public HeatVisionBeam(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.setNoGravity(true);
    }

    public HeatVisionBeam(Level level, LivingEntity shooter) {
        super(ModEntities.HEAT_VISION_BEAM.get(), shooter, level);
        this.owner = shooter;
        this.noPhysics = true;
        this.setNoGravity(true);
    }

    @Override
    protected void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        target.setSecondsOnFire(5);
    }

    @Override
    public void tick() {
        super.tick();
        lifeTicks++;

        // Spawn particles along the beam
        if (level().isClientSide()) {
            for (int i = 0; i < 3; i++) {
                double x = this.getX() + (this.random.nextDouble() - 0.5) * 0.5;
                double y = this.getY() + (this.random.nextDouble() - 0.5) * 0.5;
                double z = this.getZ() + (this.random.nextDouble() - 0.5) * 0.5;
                level().addParticle(ParticleTypes.FLAME, x, y, z, 0, 0, 0);
            }
        }

        if (lifeTicks >= MAX_LIFE) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity entity = result.getEntity();
        float damage = 10.0f;
        if (entity instanceof LivingEntity living) {
            living.hurt(DamageSource.mobProjectile(this, owner), damage);
            living.setSecondsOnFire(5);
        }
        this.discard();
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean isNoPhysics() {
        return true;
    }
}