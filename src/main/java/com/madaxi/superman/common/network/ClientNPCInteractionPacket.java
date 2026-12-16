package com.madaxi.superman.common.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientNPCInteractionPacket {
    private final int npcEntityId;
    private final String interactionType;
    private final String dialogueKey;

    public ClientNPCInteractionPacket(int npcEntityId, String interactionType, String dialogueKey) {
        this.npcEntityId = npcEntityId;
        this.interactionType = interactionType;
        this.dialogueKey = dialogueKey;
    }

    public static void encode(ClientNPCInteractionPacket packet, FriendlyByteBuf buf) {
        buf.writeInt(packet.npcEntityId);
        buf.writeUtf(packet.interactionType);
        buf.writeUtf(packet.dialogueKey);
    }

    public static ClientNPCInteractionPacket decode(FriendlyByteBuf buf) {
        return new ClientNPCInteractionPacket(buf.readInt(), buf.readUtf(), buf.readUtf());
    }

    public static void handle(ClientNPCInteractionPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            // Handle NPC interaction on client (show dialogue UI, play sounds, etc.)
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null) {
                var npc = mc.level.getEntity(packet.npcEntityId);
                if (npc != null) {
                    // Show dialogue, trigger animations, etc.
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}