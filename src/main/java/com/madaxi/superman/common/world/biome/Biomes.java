package com.madaxi.superman.common.world.biome;

import com.madaxi.superman.SupermanMod;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class Biomes {
    public static final DeferredRegister<Biome> BIOMES = DeferredRegister.create(Registries.BIOME, SupermanMod.MOD_ID);

    public static final ResourceKey<Biome> KRYPTON_SURFACE_KEY = ResourceKey.create(Registries.BIOME, new ResourceLocation(SupermanMod.MOD_ID, "krypton_surface"));
    public static final RegistryObject<Biome> KRYPTON_SURFACE = BIOMES.register("krypton_surface", () -> createKryptonSurfaceBiome());

    public static final ResourceKey<Biome> PHANTOM_ZONE_SURFACE_KEY = ResourceKey.create(Registries.BIOME, new ResourceLocation(SupermanMod.MOD_ID, "phantom_zone_surface"));
    public static final RegistryObject<Biome> PHANTOM_ZONE_SURFACE = BIOMES.register("phantom_zone_surface", () -> createPhantomZoneSurfaceBiome());

    public static final ResourceKey<Biome> FORTRESS_SURFACE_KEY = ResourceKey.create(Registries.BIOME, new ResourceLocation(SupermanMod.MOD_ID, "fortress_surface"));
    public static final RegistryObject<Biome> FORTRESS_SURFACE = BIOMES.register("fortress_surface", () -> createFortressSurfaceBiome());

    private static Biome createKryptonSurfaceBiome() {
        return new Biome.BiomeBuilder()
                .precipitation(Biome.Precipitation.NONE)
                .biomeCategory(Biome.BiomeCategory.NONE)
                .temperature(2.0f)
                .downfall(0.0f)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x8B0000)
                        .waterFogColor(0x8B0000)
                        .fogColor(0xFF4500)
                        .skyColor(0xFF4500)
                        .ambientMoodSound(null)
                        .build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .generationSettings(new BiomeGenerationSettings.Builder()
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, () -> net.minecraft.world.level.levelgen.placement.PlacedFeatures.EMPTY)
                        .build())
                .build();
    }

    private static Biome createPhantomZoneSurfaceBiome() {
        return new Biome.BiomeBuilder()
                .precipitation(Biome.Precipitation.NONE)
                .biomeCategory(Biome.BiomeCategory.NONE)
                .temperature(0.5f)
                .downfall(0.0f)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x4B0082)
                        .waterFogColor(0x4B0082)
                        .fogColor(0x800080)
                        .skyColor(0x4B0082)
                        .ambientMoodSound(null)
                        .build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .generationSettings(new BiomeGenerationSettings.Builder()
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, () -> net.minecraft.world.level.levelgen.placement.PlacedFeatures.EMPTY)
                        .build())
                .build();
    }

    private static Biome createFortressSurfaceBiome() {
        return new Biome.BiomeBuilder()
                .precipitation(Biome.Precipitation.NONE)
                .biomeCategory(Biome.BiomeCategory.NONE)
                .temperature(0.0f)
                .downfall(0.0f)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0xE0FFFF)
                        .waterFogColor(0xE0FFFF)
                        .fogColor(0xB0E0E6)
                        .skyColor(0x87CEEB)
                        .ambientMoodSound(null)
                        .build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .generationSettings(new BiomeGenerationSettings.Builder()
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, () -> net.minecraft.world.level.levelgen.placement.PlacedFeatures.EMPTY)
                        .build())
                .build();
    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        // Biomes are registered via DeferredRegister
    }
}