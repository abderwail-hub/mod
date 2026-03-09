package com.abderwail.mod.item;

import com.abderwail.mod.Mod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.core.component.DataComponents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Mod.MODID);

    public static final DeferredItem<Item> PLASTIC = ITEMS.registerItem("plastic", Item::new);

    public static final DeferredItem<Item> BISMUTH_HELMET = ITEMS.registerItem("plastic_helmet",
            (properties) -> new ModArmorItem(properties.humanoidArmor(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> BISMUTH_CHESTPLATE = ITEMS.registerItem("plastic_chestplate",
            (properties) -> new Item(properties.humanoidArmor(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> BISMUTH_LEGGINGS = ITEMS.registerItem("plastic_leggings",
            (properties) -> new Item(properties.humanoidArmor(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> BISMUTH_BOOTS = ITEMS.registerItem("plastic_boots",
            (properties) -> new Item(properties.humanoidArmor(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}