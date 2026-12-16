package com.madaxi.superman.init;

import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SupermanMod.MOD_ID);

    // Flight
    public static final RegistryObject<SoundEvent> FLIGHT_LOOP = SOUNDS.register("flight_loop",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "flight_loop")));
    public static final RegistryObject<SoundEvent> FLIGHT_TAKEOFF = SOUNDS.register("flight_takeoff",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "flight_takeoff")));
    public static final RegistryObject<SoundEvent> FLIGHT_LANDING = SOUNDS.register("flight_landing",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "flight_landing")));
    public static final RegistryObject<SoundEvent> FLIGHT_SUPER_BOOST = SOUNDS.register("flight_super_boost",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "flight_super_boost")));
    public static final RegistryObject<SoundEvent> FLIGHT_WIND = SOUNDS.register("flight_wind",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "flight_wind")));
    public static final RegistryObject<SoundEvent> SUPER_BOOST_CHARGE = SOUNDS.register("super_boost_charge",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_boost_charge")));
    public static final RegistryObject<SoundEvent> SUPER_BOOST_PHASE_TRANSITION = SOUNDS.register("super_boost_phase_transition",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_boost_phase_transition")));
    public static final RegistryObject<SoundEvent> SUPER_BOOST_RELEASE = SOUNDS.register("super_boost_release",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_boost_release")));
    public static final RegistryObject<SoundEvent> SUPER_BOOST_FAILED = SOUNDS.register("super_boost_failed",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_boost_failed")));
    public static final RegistryObject<SoundEvent> SUPER_BOOST_END = SOUNDS.register("super_boost_end",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_boost_end")));

    // Powers
    public static final RegistryObject<SoundEvent> HEAT_VISION = SOUNDS.register("heat_vision",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "heat_vision")));
    public static final RegistryObject<SoundEvent> FROST_BREATH = SOUNDS.register("frost_breath",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "frost_breath")));
    public static final RegistryObject<SoundEvent> SUPER_STRENGTH_IMPACT = SOUNDS.register("super_strength_impact",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_strength_impact")));
    public static final RegistryObject<SoundEvent> X_RAY_VISION_ACTIVATE = SOUNDS.register("x_ray_vision_activate",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "x_ray_vision_activate")));
    public static final RegistryObject<SoundEvent> SUPER_HEARING_PULSE = SOUNDS.register("super_hearing_pulse",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "super_hearing_pulse")));

    // Solar
    public static final RegistryObject<SoundEvent> SOLAR_CHARGE_START = SOUNDS.register("solar_charge_start",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "solar_charge_start")));
    public static final RegistryObject<SoundEvent> SOLAR_CHARGE_LOOP = SOUNDS.register("solar_charge_loop",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "solar_charge_loop")));
    public static final RegistryObject<SoundEvent> SOLAR_CHARGE_MAX = SOUNDS.register("solar_charge_max",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "solar_charge_max")));

    // Transformation
    public static final RegistryObject<SoundEvent> TRANSFORMATION_START = SOUNDS.register("transformation_start",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "transformation_start")));
    public static final RegistryObject<SoundEvent> SHIRT_RIP = SOUNDS.register("shirt_rip",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "shirt_rip")));
    public static final RegistryObject<SoundEvent> TRANSFORMATION_COMPLETE = SOUNDS.register("transformation_complete",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "transformation_complete")));

    // Origin Story
    public static final RegistryObject<SoundEvent> KRYPTON_AMBIENT = SOUNDS.register("krypton_ambient",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "krypton_ambient")));
    public static final RegistryObject<SoundEvent> SPACECRAFT_LAUNCH = SOUNDS.register("spacecraft_launch",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "spacecraft_launch")));
    public static final RegistryObject<SoundEvent> SPACECRAFT_TRAVEL = SOUNDS.register("spacecraft_travel",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "spacecraft_travel")));
    public static final RegistryObject<SoundEvent> LEVITATION_HUM = SOUNDS.register("levitation_hum",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "levitation_hum")));
    public static final RegistryObject<SoundEvent> RAVINE_WIND = SOUNDS.register("ravine_wind",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "ravine_wind")));
    public static final RegistryObject<SoundEvent> FIRST_FLIGHT_CATCH = SOUNDS.register("first_flight_catch",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "first_flight_catch")));

    // Fortress
    public static final RegistryObject<SoundEvent> FORTRESS_DOOR_OPEN = SOUNDS.register("fortress_door_open",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "fortress_door_open")));
    public static final RegistryObject<SoundEvent> FORTRESS_HUM = SOUNDS.register("fortress_hum",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "fortress_hum")));
    public static final RegistryObject<SoundEvent> JOR_EL_SPEAK = SOUNDS.register("jor_el_speak",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "jor_el_speak")));

    // Kryptonite
    public static final RegistryObject<SoundEvent> KRYPTONITE_WEAKEN = SOUNDS.register("kryptonite_weaken",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "kryptonite_weaken")));
    public static final RegistryObject<SoundEvent> KRYPTONITE_PROXIMITY = SOUNDS.register("kryptonite_proximity",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "kryptonite_proximity")));

    // Cloud
    public static final RegistryObject<SoundEvent> CLOUD_SIT = SOUNDS.register("cloud_sit",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "cloud_sit")));
    public static final RegistryObject<SoundEvent> CLOUD_AMBIENT = SOUNDS.register("cloud_ambient",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "cloud_ambient")));

    // Space
    public static final RegistryObject<SoundEvent> SPACE_AMBIENT = SOUNDS.register("space_ambient",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "space_ambient")));
    public static final RegistryObject<SoundEvent> SUN_AMBIENT = SOUNDS.register("sun_ambient",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "sun_ambient")));
    public static final RegistryObject<SoundEvent> REENTRY = SOUNDS.register("reentry",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "reentry")));

    // NPC
    public static final RegistryObject<SoundEvent> NPC_DIALOGUE = SOUNDS.register("npc_dialogue",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "npc_dialogue")));
    public static final RegistryObject<SoundEvent> CITIZEN_SCREAM = SOUNDS.register("citizen_scream",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "citizen_scream")));
    public static final RegistryObject<SoundEvent> CITIZEN_THANKS = SOUNDS.register("citizen_thanks",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "citizen_thanks")));

    // Krypto
    public static final RegistryObject<SoundEvent> KRYPTO_BARK = SOUNDS.register("krypto_bark",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "krypto_bark")));
    public static final RegistryObject<SoundEvent> KRYPTO_CAPE_GRAB = SOUNDS.register("krypto_cape_grab",
        () -> new SoundEvent(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "krypto_cape_grab")));
}