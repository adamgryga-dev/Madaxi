package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientOriginStoryPacket {
    private final SupermanData.OriginStage stage;
    private final int progress;
    private final boolean skip;

    public ClientOriginStoryPacket(SupermanData.OriginStage stage, int progress, boolean skip) {
        this.stage = stage;
        this.progress = progress;
        this.skip = skip;
    }

    public static void encode(ClientOriginStoryPacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.stage);
        buf.writeInt(packet.progress);
        buf.writeBoolean(packet.skip);
    }

    public static ClientOriginStoryPacket decode(FriendlyByteBuf buf) {
        return new ClientOriginStoryPacket(
            buf.readEnum(SupermanData.OriginStage.class),
            buf.readInt(),
            buf.readBoolean()
        );
    }

    public static void handle(ClientOriginStoryPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            mc.player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                if (packet.skip) {
                    data.setCurrentStage(SupermanData.OriginStage.COMPLETE);
                    data.setOriginProgress(100);
                    data.setOriginComplete(true);
                } else {
                    data.setCurrentStage(packet.stage);
                    data.setOriginProgress(packet.progress);
                }
            });
        });
        ctx.get().setPacketHandled(true);
    }
}