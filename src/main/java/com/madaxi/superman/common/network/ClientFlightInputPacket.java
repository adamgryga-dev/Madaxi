package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

public class ClientFlightInputPacket {
    public final Vec3 moveInput;
    public final boolean jumpPressed;
    public final boolean sprintPressed;
    public final com.madaxi.superman.common.flight.FlightController.FlightState flightState;

    public ClientFlightInputPacket(Vec3 moveInput, boolean jumpPressed, boolean sprintPressed,
                                   com.madaxi.superman.common.flight.FlightController.FlightState flightState) {
        this.moveInput = moveInput;
        this.jumpPressed = jumpPressed;
        this.sprintPressed = sprintPressed;
        this.flightState = flightState;
    }

    public static void encode(ClientFlightInputPacket packet, FriendlyByteBuf buf) {
        buf.writeDouble(packet.moveInput.x);
        buf.writeDouble(packet.moveInput.y);
        buf.writeDouble(packet.moveInput.z);
        buf.writeBoolean(packet.jumpPressed);
        buf.writeBoolean(packet.sprintPressed);
        buf.writeEnum(packet.flightState);
    }

    public static ClientFlightInputPacket decode(FriendlyByteBuf buf) {
        return new ClientFlightInputPacket(
            new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
            buf.readBoolean(),
            buf.readBoolean(),
            buf.readEnum(com.madaxi.superman.common.flight.FlightController.FlightState.class)
        );
    }

    public static void handle(ClientFlightInputPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                // Server side - handle flight input from client
                com.madaxi.superman.common.flight.FlightController.handleFlightInput(context.getSender(), packet);
            }
        });
        context.setPacketHandled(true);
    }
}