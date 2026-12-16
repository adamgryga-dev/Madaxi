package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public class ClientVoiceChatPacket {
    public final String transcribedText;
    public final int targetEntityId;

    public ClientVoiceChatPacket(String transcribedText, int targetEntityId) {
        this.transcribedText = transcribedText;
        this.targetEntityId = targetEntityId;
    }

    public static void encode(ClientVoiceChatPacket packet, FriendlyByteBuf buf) {
        buf.writeUtf(packet.transcribedText);
        buf.writeInt(packet.targetEntityId);
    }

    public static ClientVoiceChatPacket decode(FriendlyByteBuf buf) {
        return new ClientVoiceChatPacket(buf.readUtf(), buf.readInt());
    }

    public static void handle(ClientVoiceChatPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                com.madaxi.superman.common.npc.NPCInteractionManager.handleVoiceInput(context.getSender(), packet.transcribedText, packet.targetEntityId);
            }
        });
        context.setPacketHandled(true);
    }
}