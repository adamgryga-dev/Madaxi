package com.madaxi.superman;

import com.madaxi.superman.init.ModDimensions;
import com.madaxi.superman.init.ModItems;
import com.madaxi.superman.init.ModBlocks;
import com.madaxi.superman.init.ModEntities;
import com.madaxi.superman.init.ModSounds;
import com.madaxi.superman.init.ModKeyBindings;
import com.madaxi.superman.init.ModCapabilities;
import com.madaxi.superman.init.ModNetworking;
import com.madaxi.superman.client.ClientSetup;
import com.madaxi.superman.common.world.gen.ModWorldGen;
import com.madaxi.superman.common.progression.ProgressionManager;
import com.madaxi.superman.common.power.PowerManager;
import com.madaxi.superman.common.flight.FlightController;
import com.madaxi.superman.common.cinematic.CinematicCameraController;
import com.madaxi.superman.common.origin.OriginStoryManager;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(SupermanMod.MOD_ID)
public class SupermanMod {
    public static final String MOD_ID = "superman";
    public static final Logger LOGGER = LogManager.getLogger();

    public SupermanMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        // Register deferred registries
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);
        ModSounds.SOUNDS.register(modEventBus);
        ModCapabilities.CAPABILITIES.register(modEventBus);

        // Common setup
        modEventBus.addListener(this::commonSetup);
        
        // Client setup
        modEventBus.addListener(this::clientSetup);

        // Register world generation
        ModWorldGen.register(modEventBus);

        // Initialize core systems
        PowerManager.init();
        FlightController.init();
        CinematicCameraController.init();
        OriginStoryManager.init();
        ProgressionManager.init();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModNetworking.register();
            ModKeyBindings.register();
            ModCapabilities.registerCapabilities();
        });
        LOGGER.info("Superman Mod common setup complete");
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ClientSetup.init();
        });
        LOGGER.info("Superman Mod client setup complete");
    }
}