package com.madaxi.superman.common.progression;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import com.madaxi.superman.common.origin.OriginStoryManager;
import net.minecraft.world.entity.player.Player;

public class ProgressionManager {
    public static void init() {
        // Initialize progression system
    }

    public static void advanceOriginStage(Player player, SupermanData.OriginStage newStage) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setCurrentStage(newStage);
            data.setOriginProgress(0);
            
            // Trigger origin story events
            OriginStoryManager.onStageChanged(player, newStage);
        });
    }

    public static void updateOriginProgress(Player player, int progress) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setOriginProgress(progress);
            
            // Check for stage completion
            if (progress >= 100) {
                SupermanData.OriginStage current = data.getCurrentStage();
                SupermanData.OriginStage next = getNextStage(current);
                if (next != null) {
                    advanceOriginStage(player, next);
                }
            }
        });
    }

    public static void unlockPower(Player player, SupermanData.PowerType powerType) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.unlockPower(powerType);
            data.setPowerLevel(powerType, 1);
        });
    }

    public static void addExperience(Player player, SupermanData.PowerType powerType, int exp) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.addPowerExperience(powerType, exp);
        });
    }

    public static void setCanFly(Player player, boolean canFly) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setCanFly(canFly);
        });
    }

    public static void setFlightSpeed(Player player, float speed) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setFlightSpeed(speed);
        });
    }

    public static void setMaxFlightSpeed(Player player, float speed) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setMaxFlightSpeed(speed);
        });
    }

    public static void setSuperBoostSpeed(Player player, float speed) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            // This would be a new field in SupermanData
        });
    }

    public static void completeRescue(Player player) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.incrementCompletedRescues();
            data.setActiveRescueId(-1);
        });
    }

    public static void startRescue(Player player, int rescueId) {
        player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
            data.setActiveRescueId(rescueId);
        });
    }

    private static SupermanData.OriginStage getNextStage(SupermanData.OriginStage current) {
        SupermanData.OriginStage[] stages = SupermanData.OriginStage.values();
        int index = current.ordinal();
        if (index + 1 < stages.length) {
            return stages[index + 1];
        }
        return null;
    }

    public static boolean hasCompletedOrigin(Player player) {
        return player.getCapability(SupermanCapabilities.SUPERMAN_DATA)
            .map(SupermanData::isOriginComplete)
            .orElse(false);
    }

    public static SupermanData.OriginStage getCurrentStage(Player player) {
        return player.getCapability(SupermanCapabilities.SUPERMAN_DATA)
            .map(SupermanData::getCurrentStage)
            .orElse(SupermanData.OriginStage.KRYPTON_START);
    }
}