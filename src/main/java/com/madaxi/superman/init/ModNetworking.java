package com.madaxi.superman.init;

import com.madaxi.superman.common.network.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModNetworking {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(SupermanMod.MOD_ID, "main"),
        () -> PROTOCOL_VERSION,
        PROTOCOL_VERSION::equals,
        NetworkRegistry.acceptMissingOrOlder(PROTOCOL_VERSION)
    );

    private static int packetId = 0;

    public static void register() {
        // Client -> Server
        registerPacket(ClientFlightInputPacket.class, ClientFlightInputPacket::encode, ClientFlightInputPacket::decode, ClientFlightInputPacket::handle);
        registerPacket(ClientPowerActivationPacket.class, ClientPowerActivationPacket::encode, ClientPowerActivationPacket::decode, ClientPowerActivationPacket::handle);
        registerPacket(ClientTransformationPacket.class, ClientTransformationPacket::encode, ClientTransformationPacket::decode, ClientTransformationPacket::handle);
        registerPacket(ClientCinematicSkipPacket.class, ClientCinematicSkipPacket::encode, ClientCinematicSkipPacket::decode, ClientCinematicSkipPacket::handle);
        registerPacket(ClientVoiceChatPacket.class, ClientVoiceChatPacket::encode, ClientVoiceChatPacket::decode, ClientVoiceChatPacket::handle);
        registerPacket(ClientCloudSitPacket.class, ClientCloudSitPacket::encode, ClientCloudSitPacket::decode, ClientCloudSitPacket::handle);
        registerPacket(ClientOriginStoryProgressPacket.class, ClientOriginStoryProgressPacket::encode, ClientOriginStoryProgressPacket::decode, ClientOriginStoryProgressPacket::handle);
        registerPacket(ClientSuperBoostPacket.class, ClientSuperBoostPacket::encode, ClientSuperBoostPacket::decode, ClientSuperBoostPacket::handle);
        registerPacket(ClientSolarChargePacket.class, ClientSolarChargePacket::encode, ClientSolarChargePacket::decode, ClientSolarChargePacket::handle);
        registerPacket(ClientRescueMissionPacket.class, ClientRescueMissionPacket::encode, ClientRescueMissionPacket::decode, ClientRescueMissionPacket::handle);
        registerPacket(ClientCinematicCameraPacket.class, ClientCinematicCameraPacket::encode, ClientCinematicCameraPacket::decode, ClientCinematicCameraPacket::handle);
        registerPacket(ClientNPCInteractionPacket.class, ClientNPCInteractionPacket::encode, ClientNPCInteractionPacket::decode, ClientNPCInteractionPacket::handle);
        registerPacket(ClientOriginStoryPacket.class, ClientOriginStoryPacket::encode, ClientOriginStoryPacket::decode, ClientOriginStoryPacket::handle);
        registerPacket(ClientFlightStatePacket.class, ClientFlightStatePacket::encode, ClientFlightStatePacket::decode, ClientFlightStatePacket::handle);
        registerPacket(ClientPowerStatePacket.class, ClientPowerStatePacket::encode, ClientPowerStatePacket::decode, ClientPowerStatePacket::handle);

        // Server -> Client
        registerPacket(ServerFlightStatePacket.class, ServerFlightStatePacket::encode, ServerFlightStatePacket::decode, ServerFlightStatePacket::handle);
        registerPacket(ServerPowerStatePacket.class, ServerPowerStatePacket::encode, ServerPowerStatePacket::decode, ServerPowerStatePacket::handle);
        registerPacket(ServerTransformationPacket.class, ServerTransformationPacket::encode, ServerTransformationPacket::decode, ServerTransformationPacket::handle);
        registerPacket(ServerCinematicCameraPacket.class, ServerCinematicCameraPacket::encode, ServerCinematicCameraPacket::decode, ServerCinematicCameraPacket::handle);
        registerPacket(ServerNPCInteractionPacket.class, ServerNPCInteractionPacket::encode, ServerNPCInteractionPacket::decode, ServerNPCInteractionPacket::handle);
        registerPacket(ServerOriginStoryPacket.class, ServerOriginStoryPacket::encode, ServerOriginStoryPacket::decode, ServerOriginStoryPacket::handle);
        registerPacket(ServerSuperBoostPacket.class, ServerSuperBoostPacket::encode, ServerSuperBoostPacket::decode, ServerSuperBoostPacket::handle);
        registerPacket(ServerSolarChargePacket.class, ServerSolarChargePacket::encode, ServerSolarChargePacket::decode, ServerSolarChargePacket::handle);
        registerPacket(ServerCloudSitPacket.class, ServerCloudSitPacket::encode, ServerCloudSitPacket::decode, ServerCloudSitPacket::handle);
        registerPacket(ServerRescueMissionPacket.class, ServerRescueMissionPacket::encode, ServerRescueMissionPacket::decode, ServerRescueMissionPacket::handle);
    }

    private static <T> void registerPacket(Class<T> packetClass,
                                           java.util.function.BiConsumer<T, FriendlyByteBuf> encoder,
                                           java.util.function.Function<FriendlyByteBuf, T> decoder,
                                           java.util.function.BiConsumer<T, NetworkDirection> handler) {
        CHANNEL.registerMessage(packetId++, packetClass, encoder, decoder, handler);
    }

    public static <T> void sendToServer(T packet) {
        CHANNEL.sendToServer(packet);
    }

    public static <T> void sendToClient(T packet, net.minecraft.server.level.ServerPlayer player) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }

    public static <T> void sendToAllClients(T packet) {
        CHANNEL.send(PacketDistributor.ALL.noArg(), packet);
    }

    public static <T> void sendToTracking(T packet, net.minecraft.world.entity.Entity entity) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), packet);
    }

    public static <T> void sendToTrackingAndSelf(T packet, net.minecraft.world.entity.Entity entity) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> entity), packet);
    }
}