package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ServerRescueMissionPacket {
    public enum RescueAction {
        START, COMPLETE, FAIL, UPDATE_PROGRESS
    }

    private final RescueAction action;
    private final int missionId;
    private final int progress;
    private final String missionType;

    public ServerRescueMissionPacket(RescueAction action, int missionId, int progress, String missionType) {
        this.action = action;
        this.missionId = missionId;
        this.progress = progress;
        this.missionType = missionType;
    }

    public static void encode(ServerRescueMissionPacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.action);
        buf.writeInt(packet.missionId);
        buf.writeInt(packet.progress);
        buf.writeUtf(packet.missionType);
    }

    public static ServerRescueMissionPacket decode(FriendlyByteBuf buf) {
        return new ServerRescueMissionPacket(
            buf.readEnum(RescueAction.class),
            buf.readInt(),
            buf.readInt(),
            buf.readUtf()
        );
    }

    public static void handle(ServerRescueMissionPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                    switch (packet.action) {
                        case START -> data.setActiveRescueId(packet.missionId);
                        case COMPLETE -> {
                            data.incrementCompletedRescues();
                            data.setActiveRescueId(-1);
                        }
                        case FAIL -> data.setActiveRescueId(-1);
                        case UPDATE_PROGRESS -> {
                            // Update mission progress
                        }
                    }
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}