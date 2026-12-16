package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerPowerStatePacket {
    private final SupermanData.PowerType powerType;
    private final boolean active;
    private final int duration;

    public ServerPowerStatePacket(SupermanData.PowerType powerType, boolean active, int duration) {
        this.powerType = powerType;
        this.active = active;
        this.duration = duration;
    }

    public static void encode(ServerPowerStatePacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.powerType);
        buf.writeBoolean(packet.active);
        buf.writeInt(packet.duration);
    }

    public static ServerPowerStatePacket decode(FriendlyByteBuf buf) {
        return new ServerPowerStatePacket(
            buf.readEnum(SupermanData.PowerType.class),
            buf.readBoolean(),
            buf.readInt()
        );
    }

    public static void handle(ServerPowerStatePacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    if (packet.active) {
                        switch (packet.powerType) {
                            case HEAT_VISION -> data.setHeatVisionActive(true);
                            case X_RAY_VISION -> data.setXRayVisionActive(true);
                            case SUPER_HEARING -> data.setSuperHearingActive(true);
                            case FROST_BREATH -> data.setFrostBreathActive(true);
                        }
                    } else {
                        switch (packet.powerType) {
                            case HEAT_VISION -> data.setHeatVisionActive(false);
                            case X_RAY_VISION -> data.setXRayVisionActive(false);
                            case SUPER_HEARING -> data.setSuperHearingActive(false);
                            case FROST_BREATH -> data.setFrostBreathActive(false);
                        }
                    }
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}