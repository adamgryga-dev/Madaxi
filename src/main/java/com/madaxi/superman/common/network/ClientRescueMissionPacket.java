package com.madaxi.superman.common.network;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientRescueMissionPacket {
    public enum RescueAction {
        START, COMPLETE, FAIL, UPDATE_PROGRESS
    }

    private final RescueAction action;
    private final int missionId;
    private final int progress;
    private final String missionType;

    public ClientRescueMissionPacket(RescueAction action, int missionId, int progress, String missionType) {
        this.action = action;
        this.missionId = missionId;
        this.progress = progress;
        this.missionType = missionType;
    }

    public static void encode(ClientRescueMissionPacket packet, FriendlyByteBuf buf) {
        buf.writeEnum(packet.action);
        buf.writeInt(packet.missionId);
        buf.writeInt(packet.progress);
        buf.writeUtf(packet.missionType);
    }

    public static ClientRescueMissionPacket decode(FriendlyByteBuf buf) {
        return new ClientRescueMissionPacket(
            buf.readEnum(RescueAction.class),
            buf.readInt(),
            buf.readInt(),
            buf.readUtf()
        );
    }

    public static void handle(ClientRescueMissionPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            mc.player.getCapability(SupermanCapabilities.SUPERMAN_DATA).ifPresent(data -> {
                switch (packet.action) {
                    case START -> data.setActiveRescueId(packet.missionId);
                    case COMPLETE -> {
                        data.incrementCompletedRescues();
                        data.setActiveRescueId(-1);
                    }
                    case FAIL -> data.setActiveRescueId(-1);
                    case UPDATE_PROGRESS -> {
                        // Update mission progress UI
                    }
                }
            });
        });
        ctx.get().setPacketHandled(true);
    }
}