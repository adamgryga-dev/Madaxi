package com.madaxi.superman.client.model;

import com.madaxi.superman.common.capability.SupermanData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SupermanModel<T extends LivingEntity> extends HumanoidModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation("madaxi_superman", "superman"), "main");

    // Body parts for animation control
    public final ModelPart cape;
    public final ModelPart capeLower;
    public final ModelPart chestSymbol;
    public final ModelPart belt;
    public final ModelPart bootsLeft;
    public final ModelPart bootsRight;

    public SupermanModel(ModelPart root) {
        super(root);
        this.cape = root.getChild("cape");
        this.capeLower = cape.getChild("cape_lower");
        this.chestSymbol = root.getChild("chest_symbol");
        this.belt = root.getChild("belt");
        this.bootsLeft = root.getChild("left_boot");
        this.bootsRight = root.getChild("right_boot");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Head (uses vanilla humanoid head)
        // Body
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.ZERO);

        // Chest symbol (S-shield)
        PartDefinition chestSymbol = body.addOrReplaceChild("chest_symbol", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-3.0F, 2.0F, -2.5F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.51F)), PartPose.ZERO);

        // Belt
        PartDefinition belt = body.addOrReplaceChild("belt", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-4.0F, 10.0F, -2.5F, 8.0F, 2.0F, 5.0F, new CubeDeformation(0.51F)), PartPose.ZERO);

        // Right arm
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(40, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

        // Left arm
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(40, 16).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        // Right leg
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.offset(-1.9F, 12.0F, 0.0F));

        // Left leg
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.offset(1.9F, 12.0F, 0.0F));

        // Right boot
        PartDefinition rightBoot = rightLeg.addOrReplaceChild("right_boot", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2.5F, 10.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.51F)), PartPose.ZERO);

        // Left boot
        PartDefinition leftBoot = leftLeg.addOrReplaceChild("left_boot", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2.5F, 10.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.51F)), PartPose.ZERO);

        // Cape (attached to body)
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.0F, 0.0F, 1.5F, 10.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        // Lower cape (for flowing animation)
        PartDefinition capeLower = cape.addOrReplaceChild("cape_lower", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-6.0F, 16.0F, 1.5F, 12.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        
        // Get Superman data for animation state
        entity.getCapability(SupermanData.CAPABILITY).ifPresent(data -> {
            animateFlight(data, ageInTicks);
            animateSuperBoost(data, ageInTicks);
            animateLevitation(data, ageInTicks);
            animateCloudSitting(data, ageInTicks);
            animateTransformation(data, ageInTicks);
            animateCape(data, ageInTicks, limbSwing, limbSwingAmount);
        });
    }

    private void animateFlight(SupermanData data, float ageInTicks) {
        if (data.isFlying()) {
            // Flight pose: arms forward, legs back, body horizontal
            float flightProgress = data.getFlightAnimationProgress();
            
            // Body leans forward
            this.body.xRot = Mth.lerp(flightProgress, 0, -Mth.HALF_PI);
            this.body.y = Mth.lerp(flightProgress, 0, 12);
            
            // Arms forward (Superman pose)
            this.rightArm.xRot = Mth.lerp(flightProgress, 0, -Mth.HALF_PI);
            this.rightArm.zRot = Mth.lerp(flightProgress, 0, -0.3f);
            this.leftArm.xRot = Mth.lerp(flightProgress, 0, -Mth.HALF_PI);
            this.leftArm.zRot = Mth.lerp(flightProgress, 0, 0.3f);
            
            // Legs back
            this.rightLeg.xRot = Mth.lerp(flightProgress, 0, 0.5f);
            this.leftLeg.xRot = Mth.lerp(flightProgress, 0, 0.5f);
            
            // Head looks forward
            this.head.xRot = Mth.lerp(flightProgress, 0, 0.2f);
        }
    }

    private void animateSuperBoost(SupermanData data, float ageInTicks) {
        if (data.isSuperBoostCharging() || data.isSuperBoostActive()) {
            int phase = data.getSuperBoostPhase();
            float phaseProgress = data.getSuperBoostPhaseProgress();
            
            switch (phase) {
                case 0 -> { // Phase 1: Arms spread outward
                    float progress = phaseProgress;
                    this.rightArm.xRot = Mth.lerp(progress, this.rightArm.xRot, -0.5f);
                    this.rightArm.zRot = Mth.lerp(progress, this.rightArm.zRot, -1.2f);
                    this.rightArm.y = Mth.lerp(progress, this.rightArm.y, 4);
                    this.leftArm.xRot = Mth.lerp(progress, this.leftArm.xRot, -0.5f);
                    this.leftArm.zRot = Mth.lerp(progress, this.leftArm.zRot, 1.2f);
                    this.leftArm.y = Mth.lerp(progress, this.leftArm.y, 4);
                }
                case 1 -> { // Phase 2: Arms move backward
                    float progress = phaseProgress;
                    this.rightArm.xRot = Mth.lerp(progress, -0.5f, 0.8f);
                    this.rightArm.zRot = Mth.lerp(progress, -1.2f, -0.2f);
                    this.rightArm.y = Mth.lerp(progress, 4, 2);
                    this.leftArm.xRot = Mth.lerp(progress, -0.5f, 0.8f);
                    this.leftArm.zRot = Mth.lerp(progress, 1.2f, 0.2f);
                    this.leftArm.y = Mth.lerp(progress, 4, 2);
                }
                case 2 -> { // Phase 3: Body leans forward
                    float progress = phaseProgress;
                    this.body.xRot = Mth.lerp(progress, this.body.xRot, -Mth.HALF_PI - 0.3f);
                    this.body.y = Mth.lerp(progress, this.body.y, 14);
                    this.rightArm.xRot = Mth.lerp(progress, 0.8f, 1.2f);
                    this.leftArm.xRot = Mth.lerp(progress, 0.8f, 1.2f);
                }
                case 3 -> { // Phase 4: Sudden acceleration (brief)
                    // Body fully aerodynamic
                    this.body.xRot = -Mth.HALF_PI - 0.4f;
                    this.rightArm.xRot = 1.3f;
                    this.leftArm.xRot = 1.3f;
                    this.rightArm.zRot = -0.1f;
                    this.leftArm.zRot = 0.1f;
                }
                case 4 -> { // Phase 5: Cinematic camera (hold pose)
                    // Maintain aerodynamic pose
                    this.body.xRot = -Mth.HALF_PI - 0.4f;
                    this.rightArm.xRot = 1.3f;
                    this.leftArm.xRot = 1.3f;
                }
            }
        }
    }

    private void animateLevitation(SupermanData data, float ageInTicks) {
        if (data.isLevitating()) {
            float height = data.getLevitationHeight();
            float progress = height / 2.0f; // Max 2 blocks
            
            // Body horizontal (lying down)
            this.body.xRot = -Mth.HALF_PI;
            this.body.y = 12 + height * 16; // Convert blocks to pixels
            
            // Arms droop slightly
            this.rightArm.xRot = -Mth.HALF_PI + 0.3f;
            this.rightArm.zRot = -0.2f;
            this.leftArm.xRot = -Mth.HALF_PI + 0.3f;
            this.leftArm.zRot = 0.2f;
            
            // Legs straight
            this.rightLeg.xRot = 0;
            this.leftLeg.xRot = 0;
            
            // Head relaxed
            this.head.xRot = 0.2f;
        }
    }

    private void animateCloudSitting(SupermanData data, float ageInTicks) {
        if (data.isCloudSitting()) {
            // Sitting pose on cloud
            this.body.xRot = 0.2f;
            this.body.y = 10;
            
            // Legs bent
            this.rightLeg.xRot = 1.2f;
            this.rightLeg.y = 14;
            this.leftLeg.xRot = 1.2f;
            this.leftLeg.y = 14;
            
            // Arms resting on knees
            this.rightArm.xRot = 0.5f;
            this.rightArm.zRot = -0.3f;
            this.leftArm.xRot = 0.5f;
            this.leftArm.zRot = 0.3f;
            
            // Head looking around
            this.head.xRot = -0.1f;
        }
    }

    private void animateTransformation(SupermanData data, float ageInTicks) {
        if (data.isTransforming()) {
            float progress = data.getTransformationProgress();
            
            // Shirt ripping animation would be handled by texture/geometry changes
            // For model, we can show the suit emerging
            if (progress > 0.5f) {
                // Superman suit visible
                this.chestSymbol.visible = true;
                this.belt.visible = true;
                this.cape.visible = true;
            } else {
                // Clark Kent clothes (would be separate model layers)
                this.chestSymbol.visible = false;
                this.belt.visible = false;
                this.cape.visible = false;
            }
        }
    }

    private void animateCape(SupermanData data, float ageInTicks, float limbSwing, float limbSwingAmount) {
        // Cape physics simulation
        float windStrength = data.isFlying() ? 1.0f : 0.0f;
        if (data.isSuperBoostActive()) windStrength = 2.0f;
        
        // Cape flows backward when flying
        float capeWave = Mth.sin(ageInTicks * 0.1f) * 0.1f * windStrength;
        float capeFlutter = Mth.sin(ageInTicks * 0.3f) * 0.05f * windStrength;
        
        this.cape.xRot = -0.2f * windStrength + capeWave;
        this.cape.zRot = capeFlutter;
        
        this.capeLower.xRot = -0.4f * windStrength + capeWave * 1.5f;
        this.capeLower.zRot = capeFlutter * 1.5f;
        this.capeLower.y = 16 + Mth.sin(ageInTicks * 0.2f) * 2.0f * windStrength;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        // Render with Superman suit texture
        super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}