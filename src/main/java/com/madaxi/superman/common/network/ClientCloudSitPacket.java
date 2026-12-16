package com.madaxi.superman.common.network;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public class ClientCloudSitPacket {
    public final boolean sitDown;
    public final BlockPos cloudPos;

    public ClientCloudSitPacket(boolean sitDown, BlockPos cloudPos) {
        this.sitDown = sitDown;
        this.cloudPos = cloudPos;
    }

    public static void encode(ClientCloudSitPacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.sitDown);
        if (packet.cloudPos != null) {
            buf.writeLong(packet.cloudPos.asLong());
        } else {
            buf.writeLong(0L);
        }
    }

    public static ClientCloudSitPacket decode(FriendlyByteBuf buf) {
        boolean sitDown = buf.readBoolean();
        long posLong = buf.readLong();
        BlockPos pos = posLong != 0L ? BlockPos.of(posLong) : null;
        return new ClientCloudSitPacket(sitDown, pos);
    }

    public static void handle(ClientCloudSitPacket packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            if (context.getSender() != null) {
                com.madaxi.superman.common.cloud.CloudInteractionManager.handleCloudSit(context.getSender(), packet.sitDown, packet.cloudPos);
            }
        });
        context.setPacketHandled(true);
    }
}