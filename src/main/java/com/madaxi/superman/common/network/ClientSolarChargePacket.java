package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientSolarChargePacket {
    private final boolean charging;
    private final float charge;
    private final float maxCharge;
    private final boolean maxReached;

    public ClientSolarChargePacket(boolean charging, float charge, float maxCharge, boolean maxReached) {
        this.charging = charging;
        this.charge = charge;
        this.maxCharge = maxCharge;
        this.maxReached = maxReached;
    }

    public static void encode(ClientSolarChargePacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.charging);
        buf.writeFloat(packet.charge);
        buf.writeFloat(packet.maxCharge);
        buf.writeBoolean(packet.maxReached);
    }

    public static ClientSolarChargePacket decode(FriendlyByteBuf buf) {
        return new ClientSolarChargePacket(buf.readBoolean(), buf.readFloat(), buf.readFloat(), buf.readBoolean());
    }

    public static void handle(ClientSolarChargePacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            mc.player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                data.setSolarCharging(packet.charging);
                data.setSolarCharge(packet.charge);
                data.setMaxSolarCharge(packet.maxCharge);
                data.setSolarChargeMaxReached(packet.maxReached);
            });
        });
        ctx.get().setPacketHandled(true);
    }
}