package com.madaxi.superman.init;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeyBindings {
    public static KeyMapping FLIGHT_KEY;
    public static KeyMapping FLIGHT_TOGGLE;
    public static KeyMapping SUPER_BOOST_KEY;
    public static KeyMapping SOLAR_CHARGE_KEY;
    public static KeyMapping HEAT_VISION_KEY;
    public static KeyMapping X_RAY_VISION_KEY;
    public static KeyMapping SUPER_HEARING_KEY;
    public static KeyMapping FROST_BREATH_KEY;
    public static KeyMapping SUPER_STRENGTH_KEY;
    public static KeyMapping TRANSFORMATION_KEY;
    public static KeyMapping CLOUD_SIT_KEY;
    public static KeyMapping VOICE_CHAT_KEY;
    public static KeyMapping FLIGHT_ROLL_LEFT_KEY;
    public static KeyMapping FLIGHT_ROLL_RIGHT_KEY;
    public static KeyMapping FLIGHT_FLIP_FORWARD_KEY;
    public static KeyMapping FLIGHT_FLIP_BACKWARD_KEY;
    public static KeyMapping FLIGHT_BARREL_ROLL_KEY;
    public static KeyMapping ORIGIN_STORY_SKIP_KEY;

    public static void register() {
        FLIGHT_KEY = new KeyMapping("key.superman.flight", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_F, "key.categories.superman");
        FLIGHT_TOGGLE = new KeyMapping("key.superman.flight_toggle", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_F, "key.categories.superman");
        SUPER_BOOST_KEY = new KeyMapping("key.superman.super_boost", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_LEFT_SHIFT, "key.categories.superman");
        SOLAR_CHARGE_KEY = new KeyMapping("key.superman.solar_charge", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_C, "key.categories.superman");
        HEAT_VISION_KEY = new KeyMapping("key.superman.heat_vision", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_H, "key.categories.superman");
        X_RAY_VISION_KEY = new KeyMapping("key.superman.x_ray_vision", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_Y, "key.categories.superman");
        SUPER_HEARING_KEY = new KeyMapping("key.superman.super_hearing", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_J, "key.categories.superman");
        FROST_BREATH_KEY = new KeyMapping("key.superman.frost_breath", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_V, "key.categories.superman");
        SUPER_STRENGTH_KEY = new KeyMapping("key.superman.super_strength", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_G, "key.categories.superman");
        TRANSFORMATION_KEY = new KeyMapping("key.superman.transformation", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_R, "key.categories.superman");
        CLOUD_SIT_KEY = new KeyMapping("key.superman.cloud_sit", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_X, "key.categories.superman");
        VOICE_CHAT_KEY = new KeyMapping("key.superman.voice_chat", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_T, "key.categories.superman");
        FLIGHT_ROLL_LEFT_KEY = new KeyMapping("key.superman.flight_roll_left", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_Q, "key.categories.superman");
        FLIGHT_ROLL_RIGHT_KEY = new KeyMapping("key.superman.flight_roll_right", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_E, "key.categories.superman");
        FLIGHT_FLIP_FORWARD_KEY = new KeyMapping("key.superman.flight_flip_forward", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_Z, "key.categories.superman");
        FLIGHT_FLIP_BACKWARD_KEY = new KeyMapping("key.superman.flight_flip_backward", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_LEFT_CONTROL, "key.categories.superman");
        FLIGHT_BARREL_ROLL_KEY = new KeyMapping("key.superman.flight_barrel_roll", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_LEFT_ALT, "key.categories.superman");
        ORIGIN_STORY_SKIP_KEY = new KeyMapping("key.superman.origin_skip", KeyConflictContext.IN_GAME, GLFW.GLFW_KEY_ESCAPE, "key.categories.superman");
    }

    @SubscribeEvent
    public static void onKeyMappingRegister(RegisterKeyMappingsEvent event) {
        register();
        event.register(FLIGHT_KEY);
        event.register(FLIGHT_TOGGLE);
        event.register(SUPER_BOOST_KEY);
        event.register(SOLAR_CHARGE_KEY);
        event.register(HEAT_VISION_KEY);
        event.register(X_RAY_VISION_KEY);
        event.register(SUPER_HEARING_KEY);
        event.register(FROST_BREATH_KEY);
        event.register(SUPER_STRENGTH_KEY);
        event.register(TRANSFORMATION_KEY);
        event.register(CLOUD_SIT_KEY);
        event.register(VOICE_CHAT_KEY);
        event.register(FLIGHT_ROLL_LEFT_KEY);
        event.register(FLIGHT_ROLL_RIGHT_KEY);
        event.register(FLIGHT_FLIP_FORWARD_KEY);
        event.register(FLIGHT_FLIP_BACKWARD_KEY);
        event.register(FLIGHT_BARREL_ROLL_KEY);
        event.register(ORIGIN_STORY_SKIP_KEY);
    }
}