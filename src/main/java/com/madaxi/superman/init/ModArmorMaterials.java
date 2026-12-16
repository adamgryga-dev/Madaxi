package com.madaxi.superman.init;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final ArmorMaterial SUPERMAN_SUIT = new ArmorMaterial() {
        @Override
        public int getDurabilityForType(net.minecraft.world.item.ArmorItem.Type type) {
            return new int[]{13, 15, 16, 11}[type.ordinal()] * 100; // Extremely durable
        }

        @Override
        public int getDefenseForType(net.minecraft.world.item.ArmorItem.Type type) {
            return new int[]{3, 8, 6, 3}[type.ordinal()] * 5; // Very high protection
        }

        @Override
        public int getEnchantmentValue() {
            return 25;
        }

        @Override
        public net.minecraft.sounds.SoundEvent getEquipSound() {
            return SoundEvents.ARMOR_EQUIP_NETHERITE;
        }

        @Override
        public Supplier<Ingredient> getRepairIngredient() {
            return () -> Ingredient.of(ModItems.KRYPTONIAN_METAL.get());
        }

        @Override
        public String getName() {
            return "superman_suit";
        }

        @Override
        public float getToughness() {
            return 5.0f; // High toughness
        }

        @Override
        public float getKnockbackResistance() {
            return 1.0f; // Full knockback resistance
        }
    };
}