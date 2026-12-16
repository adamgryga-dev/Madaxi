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

public class FortressDimension {
    public static final ResourceKey<Level> FORTRESS_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "fortress"));
    public static final ResourceKey<DimensionType> FORTRESS_DIMENSION_TYPE_KEY = ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation(SupermanMod.MOD_ID, "fortress"));
    public static final ResourceKey<LevelStem> FORTRESS_LEVEL_STEM_KEY = ResourceKey.create(Registries.LEVEL_STEM, new ResourceLocation(SupermanMod.MOD_ID, "fortress"));

    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        context.register(FORTRESS_DIMENSION_TYPE_KEY, new DimensionType(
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
        context.register(FORTRESS_LEVEL_STEM_KEY, new LevelStem(
                context.lookupOrThrow(Registries.DIMENSION_TYPE).getOrThrow(FORTRESS_DIMENSION_TYPE_KEY),
                biomeRegistry.getOrThrow(Biomes.FORTRESS_SURFACE)
        ));
    }
}