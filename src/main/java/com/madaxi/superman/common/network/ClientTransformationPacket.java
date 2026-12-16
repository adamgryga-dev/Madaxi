package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public class ClientTransformationPacket {
    public final boolean startTransformation;

    public ClientTransformationPacket(boolean startTransformation) {
        this.startTransformation = startTransformation;
    }

    public static void encode(ClientTransformationPacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.startTransformation);
    }

    public static ClientTransformationPacket decode(FriendlyByteBuf buf) {
        return new ClientTransformationPacket(buf.readBoolean());
    }

    public static void handle(ClientTransformationPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                com.madaxi.superman.common.transformation.TransformationManager.handleTransformation(context.getSender(), packet.startTransformation);
            }
        });
        context.setPacketHandled(true);
    }
}