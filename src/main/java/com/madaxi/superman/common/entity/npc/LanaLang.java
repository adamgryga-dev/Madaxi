package com.madaxi.superman.common.entity.npc;

import com.madaxi.superman.init.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class LanaLang extends Mob {
    public LanaLang(EntityType<? extends Mob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25)
            .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.LANA_LANG_AMBIENT.get();
    }

    @Override
    public SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.LANA_LANG_HURT.get();
    }

    @Override
    public SoundEvent getDeathSound() {
        return ModSounds.LANA_LANG_DEATH.get();
    }

    @Override
    public MobType getMobType() {
        return MobType.HUMAN;
    }

    public void onWitnessFlight(Player player) {
        if (!level().isClientSide()) {
            sendDialogue(player, "lana_lang.witness_flight");
        }
    }

    private void sendDialogue(Player player, String translationKey) {
        // Send packet to client to display dialogue
    }
}