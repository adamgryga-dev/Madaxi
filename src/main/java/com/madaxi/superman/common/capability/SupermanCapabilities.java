package com.madaxi.superman.common.capability;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.INBTSerializable;

public class SupermanCapabilities {
    public static class Storage implements Capability.IStorage<SupermanData> {
        @Override
        public CompoundTag writeNBT(Capability<SupermanData> capability, SupermanData instance, CompoundTag nbt) {
            return instance.serializeNBT();
        }

        @Override
        public void readNBT(Capability<SupermanData> capability, SupermanData instance, CompoundTag nbt) {
            instance.deserializeNBT(nbt);
        }
    }

    public static class Factory implements Capability.Factory<SupermanData> {
        @Override
        public SupermanData create() {
            return new SupermanData();
        }
    }
}