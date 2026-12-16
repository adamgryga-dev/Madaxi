package com.madaxi.superman.init;

import com.madaxi.superman.common.capability.SupermanCapabilities;
import com.madaxi.superman.common.capability.SupermanData;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModCapabilities {
    public static final Capability<SupermanData> SUPERMAN_DATA = CapabilityManager.get(new CapabilityToken<>() {});

    public static void registerCapabilities() {
        CapabilityManager.INSTANCE.register(SupermanData.class, new SupermanCapabilities.Storage(), SupermanCapabilities.Factory::new);
    }

    @SubscribeEvent
    public static void onAttachCapabilitiesPlayer(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player player) {
            if (!player.getCapability(SUPERMAN_DATA).isPresent()) {
                event.addCapability(new net.minecraft.resources.ResourceLocation(SupermanMod.MOD_ID, "superman_data"),
                    new ICapabilityProvider() {
                        private final LazyOptional<SupermanData> instance = LazyOptional.of(() -> new SupermanData());

                        @NotNull
                        @Override
                        public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
                            return cap == SUPERMAN_DATA ? instance.cast() : LazyOptional.empty();
                        }
                    });
            }
        }
    }
}