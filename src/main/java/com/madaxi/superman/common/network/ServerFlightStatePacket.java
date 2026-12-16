package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.flight.FlightController;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerFlightStatePacket {
    private final FlightController.FlightState state;
    private final double x, y, z;
    private final float yaw, pitch;

    public ServerFlightStatePacket(FlightController.FlightState state, double x, double y, double z, float yaw, float pitch) {
        this.state = state;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public static void encode(ServerFlightStatePacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.state);
        buf.writeDouble(packet.x);
        buf.writeDouble(packet.y);
        buf.writeDouble(packet.z);
        buf.writeFloat(packet.yaw);
        buf.writeFloat(packet.pitch);
    }

    public static ServerFlightStatePacket decode(FriendlyByteBuf buf) {
        return new ServerFlightStatePacket(
            buf.readEnum(FlightController.FlightState.class),
            buf.readDouble(), buf.readDouble(), buf.readDouble(),
            buf.readFloat(), buf.readFloat()
        );
    }

    public static void handle(ServerFlightStatePacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    data.setFlightState(packet.state);
                    // Sync flight state to other clients tracking this player
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}