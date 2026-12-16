package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public class ClientCinematicSkipPacket {
    public final String cinematicId;

    public ClientCinematicSkipPacket(String cinematicId) {
        this.cinematicId = cinematicId;
    }

    public static void encode(ClientCinematicSkipPacket packet, FriendlyByteBuf buf) {
        buf.writeUtf(packet.cinematicId);
    }

    public static ClientCinematicSkipPacket decode(FriendlyByteBuf buf) {
        return new ClientCinematicSkipPacket(buf.readUtf());
    }

    public static void handle(ClientCinematicSkipPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                com.madaxi.superman.common.cinematic.CinematicCameraController.skipCinematic(context.getSender(), packet.cinematicId);
            }
        });
        context.setPacketHandled(true);
    }
}