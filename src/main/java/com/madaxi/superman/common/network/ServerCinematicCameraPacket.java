package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerCinematicCameraPacket {
    public enum CameraAction {
        START, END, UPDATE
    }

    private final CameraAction action;
    private final Vec3 cameraPos;
    private final Vec3 targetPos;
    private final float yaw;
    private final float pitch;
    private final int duration;

    public ServerCinematicCameraPacket(CameraAction action, Vec3 cameraPos, Vec3 targetPos, float yaw, float pitch, int duration) {
        this.action = action;
        this.cameraPos = cameraPos;
        this.targetPos = targetPos;
        this.yaw = yaw;
        this.pitch = pitch;
        this.duration = duration;
    }

    public static void encode(ServerCinematicCameraPacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.action);
        buf.writeDouble(packet.cameraPos.x);
        buf.writeDouble(packet.cameraPos.y);
        buf.writeDouble(packet.cameraPos.z);
        buf.writeDouble(packet.targetPos.x);
        buf.writeDouble(packet.targetPos.y);
        buf.writeDouble(packet.targetPos.z);
        buf.writeFloat(packet.yaw);
        buf.writeFloat(packet.pitch);
        buf.writeInt(packet.duration);
    }

    public static ServerCinematicCameraPacket decode(FriendlyByteBuf buf) {
        return new ServerCinematicCameraPacket(
            buf.readEnum(CameraAction.class),
            new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
            new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
            buf.readFloat(), buf.readFloat(), buf.readInt()
        );
    }

    public static void handle(ServerCinematicCameraPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                // Forward to client for cinematic camera handling
                // This would be handled by a client-side packet
            }
        });
        ctx.get().setPacketHandled(true);
    }
}