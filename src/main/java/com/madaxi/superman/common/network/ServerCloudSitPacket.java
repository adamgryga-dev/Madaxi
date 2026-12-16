package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerCloudSitPacket {
    private final boolean sitting;
    private final BlockPos cloudPos;

    public ServerCloudSitPacket(boolean sitting, BlockPos cloudPos) {
        this.sitting = sitting;
        this.cloudPos = cloudPos;
    }

    public static void encode(ServerCloudSitPacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.sitting);
        if (packet.cloudPos != null) {
            buf.writeBoolean(true);
            buf.writeLong(packet.cloudPos.asLong());
        } else {
            buf.writeBoolean(false);
        }
    }

    public static ServerCloudSitPacket decode(FriendlyByteBuf buf) {
        boolean sitting = buf.readBoolean();
        BlockPos pos = null;
        if (buf.readBoolean()) {
            pos = BlockPos.of(buf.readLong());
        }
        return new ServerCloudSitPacket(sitting, pos);
    }

    public static void handle(ServerCloudSitPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    data.setCloudSitting(packet.sitting);
                    data.setCloudSitPos(packet.cloudPos);
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}