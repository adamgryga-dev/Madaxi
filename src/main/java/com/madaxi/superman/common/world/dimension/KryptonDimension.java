package com.madaxi.superman.common.world.dimension;

import com.madaxi.superman.SupermanMod;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

public class KryptonDimension {
    public static final ResourceKey<Level> KRYPTON_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "krypton"));
    public static final ResourceKey<DimensionType> KRYPTON_DIMENSION_TYPE_KEY = ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation(SupermanMod.MOD_ID, "krypton"));
    public static final ResourceKey<LevelStem> KRYPTON_LEVEL_STEM_KEY = ResourceKey.create(Registries.LEVEL_STEM, new ResourceLocation(SupermanMod.MOD_ID, "krypton"));

    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        context.register(KRYPTON_DIMENSION_TYPE_KEY, new DimensionType(
                DimensionType.NO_FIXED_TIME,
                true,
                false,
                false,
                true,
                1.0,
                true,
                false,
                256,
                256,
                256,
                BlockTags.INFINIBURN_OVERWORLD,
                ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation("minecraft", "overworld")),
                1.0f,
                new DimensionType.MonsterSettings(false, false, 0, 0)
        ));
    }

    public static void bootstrapStem(BootstrapContext<LevelStem> context) {
        HolderGetter<Biome> biomeRegistry = context.lookup(Registries.BIOME);
        context.register(KRYPTON_LEVEL_STEM_KEY, new LevelStem(
                context.lookupOrThrow(Registries.DIMENSION_TYPE).getOrThrow(KRYPTON_DIMENSION_TYPE_KEY),
                biomeRegistry.getOrThrow(Biomes.KRYPTON_SURFACE)
        ));
    }
}