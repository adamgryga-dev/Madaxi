package com.madaxi.superman.common.cinematic;

import com.madaxi.superman.client.CinematicCamera;
import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class CinematicCameraController {
    public static void init() {
        // Initialize cinematic camera system
    }

    public static void startCinematic(Player player, Vec3 cameraPos, Vec3 targetPos, float yaw, float pitch, int duration) {
        if (player.level().isClientSide()) {
            CinematicCamera.startCinematic(cameraPos, targetPos, yaw, pitch, duration);
        }
    }

    public static void endCinematic(Player player) {
        if (player.level().isClientSide()) {
            CinematicCamera.endCinematic(player);
        }
    }

    public static void startSuperBoostCinematic(Player player) {
        if (player.level().isClientSide()) {
            float yawRad = (float) Math.toRadians(player.getYRot());
            float pitchRad = (float) Math.toRadians(-player.getXRot());

            Vec3 lookDir = new Vec3(
                -Mth.sin(yawRad) * Mth.cos(pitchRad),
                -Mth.sin(pitchRad),
                Mth.cos(yawRad) * Mth.cos(pitchRad)
            );

            Vec3 rightDir = new Vec3(-Mth.sin(yawRad + Mth.HALF_PI), 0, Mth.cos(yawRad + Mth.HALF_PI));

            Vec3 cameraPos = player.position().add(lookDir.scale(-10)).add(0, 4, 0).add(rightDir.scale(3));
            Vec3 targetPos = player.position().add(lookDir.scale(5)).add(0, 1.6, 0);

            CinematicCamera.startCinematic(cameraPos, targetPos, player.getYRot() + 180, 15, 40); // 2 seconds = 40 ticks
        }
    }

    public static boolean isCinematicActive() {
        return CinematicCamera.isActive();
    }
}