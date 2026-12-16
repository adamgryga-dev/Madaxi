package com.madaxi.superman.client.renderer;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.client.model.SupermanModel;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SupermanRenderer extends LivingEntityRenderer<Player, SupermanModel<Player>> {
    private static final ResourceLocation SUPERMAN_TEXTURE = new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/superman.png");
    private static final ResourceLocation SUPERMAN_CAPE_TEXTURE = new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/superman_cape.png");
    private static final ResourceLocation CLARK_KENT_TEXTURE = new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/clark_kent.png");

    public SupermanRenderer(EntityRendererProvider.Context context) {
        super(context, new SupermanModel<>(context.bakeLayer(SupermanModel.LAYER_LOCATION)), 0.5f);
        this.addLayer(new CapeLayer(this));
        this.addLayer(new ChestSymbolLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(Player entity) {
        entity.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            if (data.isTransforming()) {
                float progress = data.getTransformationProgress();
                // Could blend between textures based on progress
            }
        });
        return SUPERMAN_TEXTURE;
    }

    @Override
    public void render(Player entity, float entityYaw, float partialTicks, net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight) {
        entity.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            // Update model animation state
            SupermanModel<Player> model = this.getModel();
            model.setupAnim(entity, 0, 0, entity.tickCount + partialTicks, entityYaw, entity.getXRot());
        });
        
        super.render(entity, entityYaw, partialTicks, bufferSource, packedLight);
    }

    // Cape rendering layer
    public static class CapeLayer extends RenderLayer<Player, SupermanModel<Player>> {
        public CapeLayer(RenderLayerParent<Player, SupermanModel<Player>> renderer) {
            super(renderer);
        }

        @Override
        public void render(net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight, Player entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            if (!entity.isInvisible()) {
                SupermanModel<Player> model = this.getParentModel();
                model.cape.render(bufferSource.getBuffer(net.minecraft.client.renderer.RenderType.entityCutoutNoCull(SUPERMAN_CAPE_TEXTURE)), packedLight, 0xFFFFFFFF);
                model.capeLower.render(bufferSource.getBuffer(net.minecraft.client.renderer.RenderType.entityCutoutNoCull(SUPERMAN_CAPE_TEXTURE)), packedLight, 0xFFFFFFFF);
            }
        }
    }

    // Chest symbol layer
    public static class ChestSymbolLayer extends RenderLayer<Player, SupermanModel<Player>> {
        public ChestSymbolLayer(RenderLayerParent<Player, SupermanModel<Player>> renderer) {
            super(renderer);
        }

        @Override
        public void render(net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight, Player entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            entity.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                if (data.isTransforming() && data.getTransformationProgress() < 0.5f) {
                    return; // Don't render symbol during early transformation
                }
            });
            
            SupermanModel<Player> model = this.getParentModel();
            if (model.chestSymbol.visible) {
                model.chestSymbol.render(bufferSource.getBuffer(net.minecraft.client.renderer.RenderType.entityCutoutNoCull(SUPERMAN_TEXTURE)), packedLight, 0xFFFFFFFF);
            }
        }
    }
}