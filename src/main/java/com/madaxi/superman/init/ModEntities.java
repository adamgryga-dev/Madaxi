package com.madaxi.superman.init;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SupermanMod.MOD_ID);

    // NPCs
    public static final RegistryObject<EntityType<JonathanKent>> JONATHAN_KENT = ENTITIES.register("jonathan_kent",
        () -> EntityType.Builder.of(JonathanKent::new, MobCategory.CREATURE)
            .sized(0.6f, 1.95f)
            .build("jonathan_kent"));

    public static final RegistryObject<EntityType<MarthaKent>> MARTHA_KENT = ENTITIES.register("martha_kent",
        () -> EntityType.Builder.of(MarthaKent::new, MobCategory.CREATURE)
            .sized(0.6f, 1.85f)
            .build("martha_kent"));

    public static final RegistryObject<EntityType<LoisLane>> LOIS_LANE = ENTITIES.register("lois_lane",
        () -> EntityType.Builder.of(LoisLane::new, MobCategory.CREATURE)
            .sized(0.6f, 1.75f)
            .build("lois_lane"));

    public static final RegistryObject<EntityType<LanaLang>> LANA_LANG = ENTITIES.register("lana_lang",
        () -> EntityType.Builder.of(LanaLang::new, MobCategory.CREATURE)
            .sized(0.6f, 1.7f)
            .build("lana_lang"));

    public static final RegistryObject<EntityType<Citizen>> CITIZEN = ENTITIES.register("citizen",
        () -> EntityType.Builder.of(Citizen::new, MobCategory.CREATURE)
            .sized(0.6f, 1.8f)
            .build("citizen"));

    // Krypto
    public static final RegistryObject<EntityType<Krypto>> KRYPTO = ENTITIES.register("krypto",
        () -> EntityType.Builder.of(Krypto::new, MobCategory.CREATURE)
            .sized(0.7f, 0.9f)
            .build("krypto"));

    // Fortress
    public static final RegistryObject<EntityType<FortressRobot>> FORTRESS_ROBOT = ENTITIES.register("fortress_robot",
        () -> EntityType.Builder.of(FortressRobot::new, MobCategory.CREATURE)
            .sized(1.0f, 2.5f)
            .build("fortress_robot"));

    public static final RegistryObject<EntityType<JorElHologram>> JOR_EL_HOLOGRAM = ENTITIES.register("jor_el_hologram",
        () -> EntityType.Builder.of(JorElHologram::new, MobCategory.MISC)
            .sized(0.6f, 2.0f)
            .build("jor_el_hologram"));

    // Spacecraft
    public static final RegistryObject<EntityType<KryptonianSpacecraft>> KRYPTONIAN_SPACECRAFT = ENTITIES.register("kryptonian_spacecraft",
        () -> EntityType.Builder.of(KryptonianSpacecraft::new, MobCategory.MISC)
            .sized(10.0f, 8.0f)
            .build("kryptonian_spacecraft"));

    // Projectiles
    public static final RegistryObject<EntityType<HeatVisionBeam>> HEAT_VISION_BEAM = ENTITIES.register("heat_vision_beam",
        () -> EntityType.Builder.of(HeatVisionBeam::new, MobCategory.MISC)
            .sized(0.5f, 0.5f)
            .clientTrackingRange(100)
            .updateInterval(1)
            .build("heat_vision_beam"));

    public static final RegistryObject<EntityType<FrostBreath>> FROST_BREATH = ENTITIES.register("frost_breath",
        () -> EntityType.Builder.of(FrostBreath::new, MobCategory.MISC)
            .sized(2.0f, 2.0f)
            .clientTrackingRange(50)
            .updateInterval(1)
            .build("frost_breath"));

    // Krypton
    public static final RegistryObject<EntityType<KryptonianCitizen>> KRYPTONIAN_CITIZEN = ENTITIES.register("kryptonian_citizen",
        () -> EntityType.Builder.of(KryptonianCitizen::new, MobCategory.CREATURE)
            .sized(0.6f, 1.9f)
            .build("kryptonian_citizen"));

    public static final RegistryObject<EntityType<JorEl>> JOR_EL = ENTITIES.register("jor_el",
        () -> EntityType.Builder.of(JorEl::new, MobCategory.CREATURE)
            .sized(0.6f, 1.95f)
            .build("jor_el"));

    public static final RegistryObject<EntityType<LaraLorVan>> LARA_LOR_VAN = ENTITIES.register("lara_lor_van",
        () -> EntityType.Builder.of(LaraLorVan::new, MobCategory.CREATURE)
            .sized(0.6f, 1.8f)
            .build("lara_lor_van"));
}