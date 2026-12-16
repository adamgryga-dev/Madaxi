package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

public class ClientFlightInputPacket {
    public final float yaw;
    public final float pitch;
    public final boolean forward;
    public final boolean backward;
    public final boolean left;
    public final boolean right;
    public final boolean up;
    public final boolean down;
    public final boolean boost;
    public final boolean rollLeft;
    public final boolean rollRight;
    public final boolean flipForward;
    public final boolean flipBackward;
    public final boolean barrelRoll;

    public ClientFlightInputPacket(float yaw, float pitch, boolean forward, boolean backward, boolean left, boolean right,
                                   boolean up, boolean down, boolean boost, boolean rollLeft, boolean rollRight,
                                   boolean flipForward, boolean flipBackward, boolean barrelRoll) {
        this.yaw = yaw;
        this.pitch = pitch;
        this.forward = forward;
        this.backward = backward;
        this.left = left;
        this.right = right;
        this.up = up;
        this.down = down;
        this.boost = boost;
        this.rollLeft = rollLeft;
        this.rollRight = rollRight;
        this.flipForward = flipForward;
        this.flipBackward = flipBackward;
        this.barrelRoll = barrelRoll;
    }

    public static void encode(ClientFlightInputPacket packet, FriendlyByteBuf buf) {
        buf.writeFloat(packet.yaw);
        buf.writeFloat(packet.pitch);
        buf.writeBoolean(packet.forward);
        buf.writeBoolean(packet.backward);
        buf.writeBoolean(packet.left);
        buf.writeBoolean(packet.right);
        buf.writeBoolean(packet.up);
        buf.writeBoolean(packet.down);
        buf.writeBoolean(packet.boost);
        buf.writeBoolean(packet.rollLeft);
        buf.writeBoolean(packet.rollRight);
        buf.writeBoolean(packet.flipForward);
        buf.writeBoolean(packet.flipBackward);
        buf.writeBoolean(packet.barrelRoll);
    }

    public static ClientFlightInputPacket decode(FriendlyByteBuf buf) {
        return new ClientFlightInputPacket(
            buf.readFloat(), buf.readFloat(),
            buf.readBoolean(), buf.readBoolean(), buf.readBoolean(), buf.readBoolean(),
            buf.readBoolean(), buf.readBoolean(), buf.readBoolean(),
            buf.readBoolean(), buf.readBoolean(), buf.readBoolean(),
            buf.readBoolean(), buf.readBoolean()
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