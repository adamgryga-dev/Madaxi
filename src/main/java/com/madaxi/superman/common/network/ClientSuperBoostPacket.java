package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientSuperBoostPacket {
    private final int phase;
    private final float progress;
    private final boolean active;
    private final boolean cinematic;

    public ClientSuperBoostPacket(int phase, float progress, boolean active, boolean cinematic) {
        this.phase = phase;
        this.progress = progress;
        this.active = active;
        this.cinematic = cinematic;
    }

    public static void encode(ClientSuperBoostPacket packet, FriendlyByteBuf buf) {
        buf.writeInt(packet.phase);
        buf.writeFloat(packet.progress);
        buf.writeBoolean(packet.active);
        buf.writeBoolean(packet.cinematic);
    }

    public static ClientSuperBoostPacket decode(FriendlyByteBuf buf) {
        return new ClientSuperBoostPacket(buf.readInt(), buf.readFloat(), buf.readBoolean(), buf.readBoolean());
    }

    public static void handle(ClientSuperBoostPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            mc.player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                data.setSuperBoostPhase(packet.phase);
                data.setSuperBoostPhaseProgress(packet.progress);
                data.setSuperBoostActive(packet.active);
                data.setSuperBoostCinematic(packet.cinematic);
            });
        });
        ctx.get().setPacketHandled(true);
    }
}