package com.madaxi.superman.init;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.world.dimension.KryptonDimension;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModDimensions {
    public static final DeferredRegister<Level> DIMENSIONS = DeferredRegister.create(Registries.DIMENSION, SupermanMod.MOD_ID);

    public static final ResourceKey<Level> KRYPTON_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "krypton"));
    public static final ResourceKey<Level> PHANTOM_ZONE_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "phantom_zone"));
    public static final ResourceKey<Level> FORTRESS_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(SupermanMod.MOD_ID, "fortress"));

    public static final RegistryObject<Level> KRYPTON = DIMENSIONS.register("krypton", () -> new KryptonDimension.LevelStem());
    public static final RegistryObject<Level> PHANTOM_ZONE = DIMENSIONS.register("phantom_zone", () -> new KryptonDimension.LevelStem());
    public static final RegistryObject<Level> FORTRESS = DIMENSIONS.register("fortress", () -> new KryptonDimension.LevelStem());

    public static void register(IEventBus eventBus) {
        DIMENSIONS.register(eventBus);
    }
}