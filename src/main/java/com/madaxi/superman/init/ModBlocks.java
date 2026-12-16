package com.madaxi.superman.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SupermanMod.MOD_ID);

    // Kryptonite
    public static final RegistryObject<Block> KRYPTONITE_ORE = BLOCKS.register("kryptonite_ore",
        () -> new Block(BlockBehaviour.Properties.of(Material.STONE, MaterialColor.COLOR_GREEN)
            .strength(5.0f, 6.0f)
            .sound(SoundType.STONE)
            .lightLevel(state -> 7)
            .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> KRYPTONITE_BLOCK = BLOCKS.register("kryptonite_block",
        () -> new Block(BlockBehaviour.Properties.of(Material.STONE, MaterialColor.COLOR_GREEN)
            .strength(10.0f, 12.0f)
            .sound(SoundType.STONE)
            .lightLevel(state -> 10)));

    // Kryptonian
    public static final RegistryObject<Block> KRYPTONIAN_CRYSTAL_BLOCK = BLOCKS.register("kryptonian_crystal_block",
        () -> new Block(BlockBehaviour.Properties.of(Material.GLASS, MaterialColor.COLOR_CYAN)
            .strength(3.0f, 10.0f)
            .sound(SoundType.GLASS)
            .lightLevel(state -> 5)
            .noOcclusion()));

    public static final RegistryObject<Block> KRYPTONIAN_METAL_BLOCK = BLOCKS.register("kryptonian_metal_block",
        () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.COLOR_LIGHT_GRAY)
            .strength(50.0f, 1200.0f)
            .sound(SoundType.METAL)));

    // Spacecraft
    public static final RegistryObject<Block> SPACECRAFT_HULL = BLOCKS.register("spacecraft_hull",
        () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.COLOR_GRAY)
            .strength(100.0f, 3600000.0f)
            .sound(SoundType.METAL)
            .noOcclusion()));

    public static final RegistryObject<Block> SPACECRAFT_CONSOLE = BLOCKS.register("spacecraft_console",
        () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.COLOR_LIGHT_GRAY)
            .strength(5.0f, 6.0f)
            .sound(SoundType.METAL)
            .lightLevel(state -> 10)
            .noOcclusion()));

    public static final RegistryObject<Block> SPACECRAFT_CRYSTAL = BLOCKS.register("spacecraft_crystal",
        () -> new Block(BlockBehaviour.Properties.of(Material.GLASS, MaterialColor.COLOR_CYAN)
            .strength(1.0f, 10.0f)
            .sound(SoundType.GLASS)
            .lightLevel(state -> 15)
            .noOcclusion()
            .instabreak()));

    // Fortress
    public static final RegistryObject<Block> FORTRESS_CRYSTAL = BLOCKS.register("fortress_crystal",
        () -> new Block(BlockBehaviour.Properties.of(Material.GLASS, MaterialColor.COLOR_CYAN)
            .strength(5.0f, 10.0f)
            .sound(SoundType.GLASS)
            .lightLevel(state -> 8)
            .noOcclusion()));

    public static final RegistryObject<Block> FORTRESS_DOOR = BLOCKS.register("fortress_door",
        () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.COLOR_LIGHT_GRAY)
            .strength(50.0f, 1200.0f)
            .sound(SoundType.METAL)
            .noOcclusion()));

    // Kent Farm
    public static final RegistryObject<Block> KENT_FARMHOUSE_WALL = BLOCKS.register("kent_farmhouse_wall",
        () -> new Block(BlockBehaviour.Properties.of(Material.WOOD, MaterialColor.COLOR_BROWN)
            .strength(3.0f)
            .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> KENT_BARN_WALL = BLOCKS.register("kent_barn_wall",
        () -> new Block(BlockBehaviour.Properties.of(Material.WOOD, MaterialColor.COLOR_BROWN)
            .strength(2.5f)
            .sound(SoundType.WOOD)));

    // Metropolis
    public static final RegistryObject<Block> METROPOLIS_CONCRETE = BLOCKS.register("metropolis_concrete",
        () -> new Block(BlockBehaviour.Properties.of(Material.STONE, MaterialColor.COLOR_GRAY)
            .strength(4.0f, 6.0f)
            .sound(SoundType.STONE)));

    public static final RegistryObject<Block> METROPOLIS_GLASS = BLOCKS.register("metropolis_glass",
        () -> new Block(BlockBehaviour.Properties.of(Material.GLASS, MaterialColor.COLOR_LIGHT_GRAY)
            .strength(0.3f)
            .sound(SoundType.GLASS)
            .noOcclusion()));

    // Cloud sitting
    public static final RegistryObject<Block> SOLID_CLOUD = BLOCKS.register("solid_cloud",
        () -> new Block(BlockBehaviour.Properties.of(Material.SNOW, MaterialColor.COLOR_WHITE)
            .strength(0.1f)
            .sound(SoundType.SNOW)
            .noOcclusion()
            .lightLevel(state -> 10)
            .friction(0.9f)
            .speedFactor(0.8f)
            .jumpFactor(1.2f)));
}