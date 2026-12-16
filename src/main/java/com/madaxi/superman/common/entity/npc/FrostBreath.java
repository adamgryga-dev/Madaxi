package com.madaxi.superman.common.entity.npc;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class FrostBreath extends AbstractArrow {
    private int lifeTicks = 0;
    private static final int MAX_LIFE = 60;
    private LivingEntity owner;

    public FrostBreath(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.setNoGravity(true);
    }

    public FrostBreath(Level level, LivingEntity shooter) {
        super(ModEntities.FROST_BREATH.get(), shooter, level);
        this.owner = shooter;
        this.noPhysics = true;
        this.setNoGravity(true);
    }

    @Override
    protected void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        target.setDeltaMovement(target.getDeltaMovement().multiply(0.5, 1.0, 0.5));
    }

    @Override
    public void tick() {
        super.tick();
        lifeTicks++;

        // Spawn frost particles
        if (level().isClientSide()) {
            for (int i = 0; i < 5; i++) {
                double x = this.getX() + (this.random.nextDouble() - 0.5) * 2.0;
                double y = this.getY() + (this.random.nextDouble() - 0.5) * 2.0;
                double z = this.getZ() + (this.random.nextDouble() - 0.5) * 2.0;
                level().addParticle(ParticleTypes.SNOWFLAKE, x, y, z, 0, -0.1, 0);
            }
        }

        if (lifeTicks >= MAX_LIFE) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity entity = result.getEntity();
        float damage = 6.0f;
        if (entity instanceof LivingEntity living) {
            living.hurt(DamageSource.mobProjectile(this, owner), damage);
            living.setDeltaMovement(living.getDeltaMovement().multiply(0.5, 1.0, 0.5));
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