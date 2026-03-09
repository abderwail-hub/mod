package com.abderwail.mod.item;

import com.abderwail.mod.Mod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.EnumMap;

public class ModArmorMaterials {
    static ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static ResourceKey<EquipmentAsset> PLASTIC =
            ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(Mod.MODID, "plastic"));

    public static final ArmorMaterial PLASTIC_ARMOR_MATERIAL = new ArmorMaterial(
            500,
            Util.make(new EnumMap<>(ArmorType.class), attribute -> {
                attribute.put(ArmorType.BOOTS, 1);
                attribute.put(ArmorType.LEGGINGS, 3);
                attribute.put(ArmorType.CHESTPLATE, 4);
                attribute.put(ArmorType.HELMET, 2);
                attribute.put(ArmorType.BODY, 5);
            }),
            10,
            SoundEvents.ARMOR_EQUIP_GENERIC,
            0.0f, 0.0f,
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Mod.MODID, "plastic")),
            PLASTIC
    );
}