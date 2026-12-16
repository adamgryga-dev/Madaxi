package com.madaxi.superman.init;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SupermanMod.MOD_ID);

    // Creative tab
    public static final RegistryObject<CreativeModeTab> SUPERMAN_TAB = ITEMS.register("superman_tab",
        () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(SUPERMAN_SUIT_CHESTPLATE.get()))
            .title(net.minecraft.network.chat.Component.translatable("itemGroup.superman"))
            .displayItems((params, output) -> {
                output.accept(SUPERMAN_SUIT_HELMET.get());
                output.accept(SUPERMAN_SUIT_CHESTPLATE.get());
                output.accept(SUPERMAN_SUIT_LEGGINGS.get());
                output.accept(SUPERMAN_SUIT_BOOTS.get());
                output.accept(KRYPTONITE_CRYSTAL.get());
                output.accept(KRYPTONIAN_CRYSTAL.get());
                output.accept(SPACECRAFT_KEY.get());
            })
            .build());

    // Superman Suit Armor
    public static final RegistryObject<Item> SUPERMAN_SUIT_HELMET = ITEMS.register("superman_suit_helmet",
        () -> new net.minecraft.world.item.ArmorItem(
            ModArmorMaterials.SUPERMAN_SUIT,
            net.minecraft.world.item.ArmorItem.Type.HELMET,
            new Item.Properties().tab(SUPERMAN_TAB).fireResistant()
        ));

    public static final RegistryObject<Item> SUPERMAN_SUIT_CHESTPLATE = ITEMS.register("superman_suit_chestplate",
        () -> new net.minecraft.world.item.ArmorItem(
            ModArmorMaterials.SUPERMAN_SUIT,
            net.minecraft.world.item.ArmorItem.Type.CHESTPLATE,
            new Item.Properties().tab(SUPERMAN_TAB).fireResistant()
        ));

    public static final RegistryObject<Item> SUPERMAN_SUIT_LEGGINGS = ITEMS.register("superman_suit_leggings",
        () -> new net.minecraft.world.item.ArmorItem(
            ModArmorMaterials.SUPERMAN_SUIT,
            net.minecraft.world.item.ArmorItem.Type.LEGGINGS,
            new Item.Properties().tab(SUPERMAN_TAB).fireResistant()
        ));

    public static final RegistryObject<Item> SUPERMAN_SUIT_BOOTS = ITEMS.register("superman_suit_boots",
        () -> new net.minecraft.world.item.ArmorItem(
            ModArmorMaterials.SUPERMAN_SUIT,
            net.minecraft.world.item.ArmorItem.Type.BOOTS,
            new Item.Properties().tab(SUPERMAN_TAB).fireResistant()
        ));

    // Kryptonite
    public static final RegistryObject<Item> KRYPTONITE_CRYSTAL = ITEMS.register("kryptonite_crystal",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant()));

    public static final RegistryObject<Item> KRYPTONITE_INGOT = ITEMS.register("kryptonite_ingot",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant()));

    // Kryptonian Technology
    public static final RegistryObject<Item> KRYPTONIAN_CRYSTAL = ITEMS.register("kryptonian_crystal",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant()));

    public static final RegistryObject<Item> KRYPTONIAN_METAL = ITEMS.register("kryptonian_metal",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant()));

    public static final RegistryObject<Item> SPACECRAFT_KEY = ITEMS.register("spacecraft_key",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant().stacksTo(1)));

    // Clark Kent items
    public static final RegistryObject<Item> CLARK_GLASSES = ITEMS.register("clark_glasses",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant().stacksTo(1)));

    public static final RegistryObject<Item> CLARK_SHIRT = ITEMS.register("clark_shirt",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant().stacksTo(1)));

    // Fortress items
    public static final RegistryObject<Item> FORTRESS_KEY = ITEMS.register("fortress_key",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant().stacksTo(1)));

    public static final RegistryObject<Item> JOR_EL_AI_CORE = ITEMS.register("jor_el_ai_core",
        () -> new Item(new Item.Properties().tab(SUPERMAN_TAB).fireResistant().stacksTo(1)));
}