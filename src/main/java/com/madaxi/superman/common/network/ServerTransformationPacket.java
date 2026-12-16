package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerTransformationPacket {
    private final boolean transforming;
    private final boolean transformed;

    public ServerTransformationPacket(boolean transforming, boolean transformed) {
        this.transforming = transforming;
        this.transformed = transformed;
    }

    public static void encode(ServerTransformationPacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.transforming);
        buf.writeBoolean(packet.transformed);
    }

    public static ServerTransformationPacket decode(FriendlyByteBuf buf) {
        return new ServerTransformationPacket(buf.readBoolean(), buf.readBoolean());
    }

    public static void handle(ServerTransformationPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    data.setTransforming(packet.transforming);
                    data.setTransformed(packet.transformed);
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}