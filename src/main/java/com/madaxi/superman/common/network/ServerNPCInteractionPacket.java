package com.madaxi.superman.common.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerNPCInteractionPacket {
    private final int npcEntityId;
    private final String interactionType;
    private final String dialogueKey;

    public ServerNPCInteractionPacket(int npcEntityId, String interactionType, String dialogueKey) {
        this.npcEntityId = npcEntityId;
        this.interactionType = interactionType;
        this.dialogueKey = dialogueKey;
    }

    public static void encode(ServerNPCInteractionPacket packet, FriendlyByteBuf buf) {
        buf.writeInt(packet.npcEntityId);
        buf.writeUtf(packet.interactionType);
        buf.writeUtf(packet.dialogueKey);
    }

    public static ServerNPCInteractionPacket decode(FriendlyByteBuf buf) {
        return new ServerNPCInteractionPacket(buf.readInt(), buf.readUtf(), buf.readUtf());
    }

    public static void handle(ServerNPCInteractionPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                // Handle NPC interaction on server
                // Trigger dialogue, quests, etc.
            }
        });
        ctx.get().setPacketHandled(true);
    }
}