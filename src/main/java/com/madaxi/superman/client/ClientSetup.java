package com.madaxi.superman.client;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.client.model.SupermanModel;
import com.madaxi.superman.client.renderer.SupermanRenderer;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import com.madaxi.superman.init.ModDimensions;
import com.madaxi.superman.init.ModEntities;
import com.madaxi.superman.init.ModKeyBindings;
import com.madaxi.superman.init.ModNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    public static final ModelLayerLocation SUPERMAN_MODEL_LAYER = new ModelLayerLocation(
            new ResourceLocation(SupermanMod.MOD_ID, "superman"), "main");

    public static void init(FMLClientSetupEvent event) {
        // Register key bindings
        ModKeyBindings.register();
        
        // Register entity renderers
        event.enqueueWork(() -> {
            // Register Superman model layer
            Minecraft.getInstance().getEntityModels().registerLayer(SUPERMAN_MODEL_LAYER, SupermanModel::createBodyLayer);
        });
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        ModKeyBindings.registerKeyMappings(event);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Register custom renderers for NPCs
        event.registerEntityRenderer(ModEntities.JONATHAN_KENT.get(), JonathanKentRenderer::new);
        event.registerEntityRenderer(ModEntities.MARTHA_KENT.get(), MarthaKentRenderer::new);
        event.registerEntityRenderer(ModEntities.KRYPTONIAN_SPACECRAFT.get(), KryptonianSpacecraftRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SUPERMAN_MODEL_LAYER, SupermanModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            if (data.isTransforming() || data.getFlightState() != SupermanData.FlightState.GROUNDED 
                    || data.isSuperBoostCharging() || data.isSuperBoostActive() 
                    || data.isLevitating() || data.isCloudSitting()) {
                // Use custom Superman model instead of default player model
                event.setCanceled(true);
                renderSupermanPlayer(event, player, data);
            }
        });
    }

    @SubscribeEvent
    public static void onClientTick(net.minecraftforge.event.TickEvent.ClientTickEvent event) {
        if (event.phase != net.minecraftforge.event.TickEvent.Phase.END) return;
        
        Minecraft mc = Minecraft.getInstance();
        net.minecraft.client.player.LocalPlayer player = mc.player;
        if (player == null) return;
        
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            // Update cinematic camera
            com.madaxi.superman.client.CinematicCamera.onClientTick();
            
            // Update flight controller
            com.madaxi.superman.common.flight.FlightController.onClientTick(event);
        });
    }

    private static void renderSupermanPlayer(RenderPlayerEvent.Pre event, Player player, com.madaxi.superman.common.capability.SupermanData data) {
        // Custom rendering logic for Superman
        // This would use the SupermanModel and SupermanRenderer
        Minecraft mc = Minecraft.getInstance();
        SupermanRenderer renderer = new SupermanRenderer(mc.getEntityRenderDispatcher());
        renderer.render(player, player.getYRot(), event.getPartialTick(), event.getPoseStack(), mc.renderBuffers().bufferSource(), 15728880);
    }

    // Placeholder renderer classes - would be fully implemented
    public static class JonathanKentRenderer extends LivingEntityRenderer<com.madaxi.superman.common.entity.npc.JonathanKent, HumanoidModel<com.madaxi.superman.common.entity.npc.JonathanKent>> {
        public JonathanKentRenderer(EntityRendererProvider.Context context) {
            super(context, new HumanoidModel<>(context.bakeLayer(HumanoidModel.createBodyLayer())), 0.5f);
        }

        @Override
        public ResourceLocation getTextureLocation(com.madaxi.superman.common.entity.npc.JonathanKent entity) {
            return new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/jonathan_kent.png");
        }
    }

    public static class MarthaKentRenderer extends LivingEntityRenderer<com.madaxi.superman.common.entity.npc.MarthaKent, HumanoidModel<com.madaxi.superman.common.entity.npc.MarthaKent>> {
        public MarthaKentRenderer(EntityRendererProvider.Context context) {
            super(context, new HumanoidModel<>(context.bakeLayer(HumanoidModel.createBodyLayer())), 0.5f);
        }

        @Override
        public ResourceLocation getTextureLocation(com.madaxi.superman.common.entity.npc.MarthaKent entity) {
            return new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/martha_kent.png");
        }
    }

    public static class KryptonianSpacecraftRenderer extends net.minecraft.client.renderer.entity.EntityRenderer<com.madaxi.superman.common.entity.vehicle.KryptonianSpacecraft> {
        public KryptonianSpacecraftRenderer(EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public void render(com.madaxi.superman.common.entity.vehicle.KryptonianSpacecraft entity, float entityYaw, float partialTicks, net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight) {
            // Render spacecraft model
        }

        @Override
        public ResourceLocation getTextureLocation(com.madaxi.superman.common.entity.vehicle.KryptonianSpacecraft entity) {
            return new ResourceLocation(SupermanMod.MOD_ID, "textures/entity/kryptonian_spacecraft.png");
        }
    }
}