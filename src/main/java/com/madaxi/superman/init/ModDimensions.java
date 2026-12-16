package com.madaxi.superman.init;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.world.biome.Biomes;
import com.madaxi.superman.common.world.dimension.FortressDimension;
import com.madaxi.superman.common.world.dimension.KryptonDimension;
import com.madaxi.superman.common.world.dimension.PhantomZoneDimension;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModDimensions {
    public static final DeferredRegister<LevelStem> LEVEL_STEMS = DeferredRegister.create(Registries.LEVEL_STEM, SupermanMod.MOD_ID);

    public static final ResourceKey<Level> KRYPTON_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "krypton"));
    public static final ResourceKey<Level> PHANTOM_ZONE_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "phantom_zone"));
    public static final ResourceKey<Level> FORTRESS_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "fortress"));

    public static final RegistryObject<LevelStem> KRYPTON = LEVEL_STEMS.register("krypton", () -> new LevelStem(
            KryptonDimension.KRYPTON_DIMENSION_TYPE_KEY,
            Biomes.KRYPTON_SURFACE_KEY
    ));
    public static final RegistryObject<LevelStem> PHANTOM_ZONE = LEVEL_STEMS.register("phantom_zone", () -> new LevelStem(
            PhantomZoneDimension.PHANTOM_ZONE_DIMENSION_TYPE_KEY,
            Biomes.PHANTOM_ZONE_SURFACE_KEY
    ));
    public static final RegistryObject<LevelStem> FORTRESS = LEVEL_STEMS.register("fortress", () -> new LevelStem(
            FortressDimension.FORTRESS_DIMENSION_TYPE_KEY,
            Biomes.FORTRESS_SURFACE_KEY
    ));

    public static void register(IEventBus eventBus) {
        LEVEL_STEMS.register(eventBus);
    }
}