package com.madaxi.superman.common.entity.npc;

import com.madaxi.superman.init.ModEntities;
import com.madaxi.superman.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class JonathanKent extends Villager {
    private static final EntityDataAccessor<Integer> CONVERSATION_STATE = SynchedEntityData.defineId(JonathanKent.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> HAS_WITNESSED_LEVITATION = SynchedEntityData.defineId(JonathanKent.class, EntityDataSerializers.BOOLEAN);

    public JonathanKent(EntityType<? extends Villager> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25f)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CONVERSATION_STATE, 0);
        this.entityData.define(HAS_WITNESSED_LEVITATION, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("ConversationState", this.entityData.get(CONVERSATION_STATE));
        compound.putBoolean("HasWitnessedLevitation", this.entityData.get(HAS_WITNESSED_LEVITATION));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.entityData.set(CONVERSATION_STATE, compound.getInt("ConversationState"));
        this.entityData.set(HAS_WITNESSED_LEVITATION, compound.getBoolean("HasWitnessedLevitation"));
    }

    public int getConversationState() {
        return this.entityData.get(CONVERSATION_STATE);
    }

    public void setConversationState(int state) {
        this.entityData.set(CONVERSATION_STATE, state);
    }

    public boolean hasWitnessedLevitation() {
        return this.entityData.get(HAS_WITNESSED_LEVITATION);
    }

    public void setWitnessedLevitation(boolean witnessed) {
        this.entityData.set(HAS_WITNESSED_LEVITATION, witnessed);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide()) {
            // Open dialogue GUI or trigger conversation
            triggerConversation(player);
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide());
    }

    private void triggerConversation(Player player) {
        int state = getConversationState();
        switch (state) {
            case 0 -> {
                // First meeting
                sendDialogue(player, "jonathan_kent.greeting");
                setConversationState(1);
            }
            case 1 -> {
                // After greeting
                sendDialogue(player, "jonathan_kent.about_clark");
                setConversationState(2);
            }
            case 2 -> {
                // About powers
                sendDialogue(player, "jonathan_kent.powers_warning");
                setConversationState(3);
            }
            default -> {
                sendDialogue(player, "jonathan_kent.generic");
            }
        }
    }

    private void sendDialogue(Player player, String translationKey) {
        // Send packet to client to display dialogue
        // Implementation would use ModNetworking
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.JONATHAN_KENT_AMBIENT.get();
    }

    @Override
    public SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.JONATHAN_KENT_HURT.get();
    }

    @Override
    public SoundEvent getDeathSound() {
        return ModSounds.JONATHAN_KENT_DEATH.get();
    }

    @Override
    public MobType getMobType() {
        return MobType.HUMAN;
    }

    public void onWitnessLevitation(Vec3 playerPos) {
        if (!hasWitnessedLevitation() && !level().isClientSide()) {
            setWitnessedLevitation(true);
            // Trigger reaction animation and dialogue
            this.lookAt(playerPos.x, playerPos.y + 1.6, playerPos.z);
            sendDialogue((Player) level().getNearestPlayer(playerPos.x, playerPos.y, playerPos.z, 10, false), "jonathan_kent.witness_levitation");
        }
    }
}