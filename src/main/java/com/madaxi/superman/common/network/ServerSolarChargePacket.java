package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerSolarChargePacket {
    private final boolean charging;
    private final float charge;
    private final float maxCharge;
    private final boolean maxReached;

    public ServerSolarChargePacket(boolean charging, float charge, float maxCharge, boolean maxReached) {
        this.charging = charging;
        this.charge = charge;
        this.maxCharge = maxCharge;
        this.maxReached = maxReached;
    }

    public static void encode(ServerSolarChargePacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.charging);
        buf.writeFloat(packet.charge);
        buf.writeFloat(packet.maxCharge);
        buf.writeBoolean(packet.maxReached);
    }

    public static ServerSolarChargePacket decode(FriendlyByteBuf buf) {
        return new ServerSolarChargePacket(buf.readBoolean(), buf.readFloat(), buf.readFloat(), buf.readBoolean());
    }

    public static void handle(ServerSolarChargePacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    data.setSolarCharging(packet.charging);
                    data.setSolarCharge(packet.charge);
                    data.setMaxSolarCharge(packet.maxCharge);
                    data.setSolarChargeMaxReached(packet.maxReached);
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}