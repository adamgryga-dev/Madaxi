package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerOriginStoryPacket {
    private final SupermanData.OriginStage stage;
    private final int progress;
    private final boolean skip;

    public ServerOriginStoryPacket(SupermanData.OriginStage stage, int progress, boolean skip) {
        this.stage = stage;
        this.progress = progress;
        this.skip = skip;
    }

    public static void encode(ServerOriginStoryPacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.stage);
        buf.writeInt(packet.progress);
        buf.writeBoolean(packet.skip);
    }

    public static ServerOriginStoryPacket decode(FriendlyByteBuf buf) {
        return new ServerOriginStoryPacket(
            buf.readEnum(SupermanData.OriginStage.class),
            buf.readInt(),
            buf.readBoolean()
        );
    }

    public static void handle(ServerOriginStoryPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    if (packet.skip) {
                        data.setCurrentStage(SupermanData.OriginStage.COMPLETE);
                        data.setOriginProgress(100);
                        data.setOriginComplete(true);
                    } else {
                        data.setCurrentStage(packet.stage);
                        data.setOriginProgress(packet.progress);
                    }
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}