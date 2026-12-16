package com.madaxi.superman.common.world.gen;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.init.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class KryptonWorldGen {
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURES = DeferredRegister.create(Registries.CONFIGURED_FEATURE, SupermanMod.MOD_ID);
    public static final DeferredRegister<PlacedFeature> PLACED_FEATURES = DeferredRegister.create(Registries.PLACED_FEATURE, SupermanMod.MOD_ID);

    public static final RegistryObject<ConfiguredFeature<?, ?>> KRYPTON_CRYSTAL_CLUSTER = CONFIGURED_FEATURES.register("krypton_crystal_cluster",
            () -> new ConfiguredFeature<>(Feature.DISK,
                    new DiskConfiguration(
                            ModBlocks.KRYPTON_CRYSTAL_BLOCK.get().defaultBlockState(),
                            4,
                            2,
                            List.of(ModBlocks.KRYPTON_STONE.get().defaultBlockState(), Blocks.STONE.defaultBlockState()),
                            3
                    )));

    public static final RegistryObject<ConfiguredFeature<?, ?>> KRYPTON_CRYSTAL_SPIRE = CONFIGURED_FEATURES.register("krypton_crystal_spire",
            () -> new ConfiguredFeature<>(Feature.SPIKE,
                    new SpikeConfiguration(
                            ModBlocks.KRYPTON_CRYSTAL_BLOCK.get().defaultBlockState(),
                            ModBlocks.KRYPTON_STONE.get().defaultBlockState(),
                            15,
                            3,
                            1
                    )));

    public static final RegistryObject<ConfiguredFeature<?, ?>> KRYPTON_RUIN = CONFIGURED_FEATURES.register("krypton_ruin",
            () -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR,
                    new RandomFeatureConfiguration(List.of(
                            new WeightedEntry<>(new ConfiguredFeature<>(Feature.END_GATEWAY, new EndGatewayConfiguration(false)), 1),
                            new WeightedEntry<>(new ConfiguredFeature<>(Feature.END_GATEWAY, new EndGatewayConfiguration(false)), 1)
                    ))));

    public static final RegistryObject<PlacedFeature> KRYPTON_CRYSTAL_CLUSTER_PLACED = PLACED_FEATURES.register("krypton_crystal_cluster_placed",
            () -> new PlacedFeature(KRYPTON_CRYSTAL_CLUSTER.getHolder().get(),
                    List.of(PlacementModifier.COUNT(12), PlacementModifier.RANGE_UNIFORM, PlacementModifier.BIOME)));

    public static final RegistryObject<PlacedFeature> KRYPTON_CRYSTAL_SPIRE_PLACED = PLACED_FEATURES.register("krypton_crystal_spire_placed",
            () -> new PlacedFeature(KRYPTON_CRYSTAL_SPIRE.getHolder().get(),
                    List.of(PlacementModifier.COUNT(4), PlacementModifier.RANGE_UNIFORM, PlacementModifier.BIOME)));

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        // Features registered via DeferredRegister
    }
}