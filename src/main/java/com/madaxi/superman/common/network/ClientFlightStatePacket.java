package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import com.madaxi.superman.common.flight.FlightController;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientFlightStatePacket {
    private final FlightController.FlightState state;
    private final double x, y, z;
    private final float yaw, pitch;

    public ClientFlightStatePacket(FlightController.FlightState state, double x, double y, double z, float yaw, float pitch) {
        this.state = state;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public static void encode(ClientFlightStatePacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.state);
        buf.writeDouble(packet.x);
        buf.writeDouble(packet.y);
        buf.writeDouble(packet.z);
        buf.writeFloat(packet.yaw);
        buf.writeFloat(packet.pitch);
    }

    public static ClientFlightStatePacket decode(FriendlyByteBuf buf) {
        return new ClientFlightStatePacket(
            buf.readEnum(FlightController.FlightState.class),
            buf.readDouble(), buf.readDouble(), buf.readDouble(),
            buf.readFloat(), buf.readFloat()
        );
    }

    public static void handle(ClientFlightStatePacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            mc.player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                data.setFlightState(packet.state);
            });
        });
        ctx.get().setPacketHandled(true);
    }
}