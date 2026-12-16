package com.madaxi.superman.common.power;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.world.entity.player.Player;

public class PowerManager {
    public static void init() {
        // Initialize power system
    }

    public static void activatePower(Player player, SupermanData.PowerType powerType) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            switch (powerType) {
                case HEAT_VISION -> data.setHeatVisionActive(true);
                case X_RAY_VISION -> data.setXRayVisionActive(true);
                case SUPER_HEARING -> data.setSuperHearingActive(true);
                case FROST_BREATH -> data.setFrostBreathActive(true);
                case SUPER_SPEED -> {
                    // Handle super speed activation
                }
            }
        });
    }

    public static void deactivatePower(Player player, SupermanData.PowerType powerType) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            switch (powerType) {
                case HEAT_VISION -> data.setHeatVisionActive(false);
                case X_RAY_VISION -> data.setXRayVisionActive(false);
                case SUPER_HEARING -> data.setSuperHearingActive(false);
                case FROST_BREATH -> data.setFrostBreathActive(false);
            }
        });
    }

    public static boolean isPowerActive(Player player, SupermanData.PowerType powerType) {
        return player.getCapability(SupermanCapabilities.SUPERMAN_DATA)
            .map(data -> {
                return switch (powerType) {
                    case HEAT_VISION -> data.isHeatVisionActive();
                    case X_RAY_VISION -> data.isXRayVisionActive();
                    case SUPER_HEARING -> data.isSuperHearingActive();
                    case FROST_BREATH -> data.isFrostBreathActive();
                    default -> false;
                };
            }).orElse(false);
    }

    public static void addPowerExperience(Player player, SupermanData.PowerType powerType, int exp) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.addPowerExperience(powerType, exp);
        });
    }
}