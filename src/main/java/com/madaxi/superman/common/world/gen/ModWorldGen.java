package com.madaxi.superman.common.world.gen;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.common.world.biome.Biomes;
import com.madaxi.superman.common.world.structure.KentFarmStructure;
import com.madaxi.superman.common.world.structure.FirstFlightRavine;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModWorldGen {
    public static final DeferredRegister<Structure> STRUCTURES = DeferredRegister.create(Registries.STRUCTURE, SupermanMod.MOD_ID);
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, SupermanMod.MOD_ID);

    public static final RegistryObject<Structure> KENT_FARM = STRUCTURES.register("kent_farm", () -> new KentFarmStructure());
    public static final RegistryObject<Structure> FIRST_FLIGHT_RAVINE = STRUCTURES.register("first_flight_ravine", () -> new FirstFlightRavine());

    public static final RegistryObject<StructureType<KentFarmStructure>> KENT_FARM_TYPE = STRUCTURE_TYPES.register("kent_farm", () -> () -> KentFarmStructure.CODEC);
    public static final RegistryObject<StructureType<FirstFlightRavine>> FIRST_FLIGHT_RAVINE_TYPE = STRUCTURE_TYPES.register("first_flight_ravine", () -> () -> FirstFlightRavine.CODEC);

    public static void register(IEventBus eventBus) {
        STRUCTURES.register(eventBus);
        STRUCTURE_TYPES.register(eventBus);
        Biomes.register(eventBus);
    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        Biomes.bootstrap(context);
    }

    public static TagKey<Biome> hasStructure(Structure structure) {
        return TagKey.create(Registries.STRUCTURE, new ResourceLocation(SupermanMod.MOD_ID, "has_structure/" + structure.getRegistryName().getPath()));
    }
}