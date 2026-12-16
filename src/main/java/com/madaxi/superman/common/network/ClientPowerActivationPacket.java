package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public class ClientPowerActivationPacket {
    public final int powerType; // SupermanData.PowerType ordinal
    public final boolean activate;

    public ClientPowerActivationPacket(int powerType, boolean activate) {
        this.powerType = powerType;
        this.activate = activate;
    }

    public static void encode(ClientPowerActivationPacket packet, FriendlyByteBuf buf) {
        buf.writeInt(packet.powerType);
        buf.writeBoolean(packet.activate);
    }

    public static ClientPowerActivationPacket decode(FriendlyByteBuf buf) {
        return new ClientPowerActivationPacket(buf.readInt(), buf.readBoolean());
    }

    public static void handle(ClientPowerActivationPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                com.madaxi.superman.common.power.PowerManager.handlePowerActivation(context.getSender(), packet.powerType, packet.activate);
            }
        });
        context.setPacketHandled(true);
    }
}