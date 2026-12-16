package com.madaxi.superman.common.network;

import com.madaxi.superman.client.CinematicCamera;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientCinematicCameraPacket {
    public enum CameraAction {
        START, END, UPDATE
    }

    private final CameraAction action;
    private final Vec3 cameraPos;
    private final Vec3 targetPos;
    private final float yaw;
    private final float pitch;
    private final int duration;

    public ClientCinematicCameraPacket(CameraAction action, Vec3 cameraPos, Vec3 targetPos, float yaw, float pitch, int duration) {
        this.action = action;
        this.cameraPos = cameraPos;
        this.targetPos = targetPos;
        this.yaw = yaw;
        this.pitch = pitch;
        this.duration = duration;
    }

    public static void encode(ClientCinematicCameraPacket packet, FriendlyByteBuf buf) {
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

    public static ClientCinematicCameraPacket decode(FriendlyByteBuf buf) {
        return new ClientCinematicCameraPacket(
            buf.readEnum(CameraAction.class),
            new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
            new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
            buf.readFloat(), buf.readFloat(), buf.readInt()
        );
    }

    public static void handle(ClientCinematicCameraPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            switch (packet.action) {
                case START -> CinematicCamera.startCinematic(packet.cameraPos, packet.targetPos, packet.yaw, packet.pitch, packet.duration);
                case END -> CinematicCamera.endCinematic(Minecraft.getInstance().player);
                case UPDATE -> {
                    // Update camera position if needed
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}