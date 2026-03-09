package com.abderwail.mod.item;

import com.abderwail.mod.item.ModArmorMaterials;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.Nullable;

public class ModArmorItem extends Item {
    public ModArmorItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        if (entity instanceof Player player) {
            if (hasFullSuitOfArmorOn(player) && hasCorrectArmorOn(player)) {
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
            } else {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }
        }
    }

    private boolean hasCorrectArmorOn(Player player) {
        Equippable boots = player.getItemBySlot(EquipmentSlot.FEET).getComponents().get(DataComponents.EQUIPPABLE);
        Equippable leggings = player.getItemBySlot(EquipmentSlot.LEGS).getComponents().get(DataComponents.EQUIPPABLE);
        Equippable chestplate = player.getItemBySlot(EquipmentSlot.CHEST).getComponents().get(DataComponents.EQUIPPABLE);
        Equippable helmet = player.getItemBySlot(EquipmentSlot.HEAD).getComponents().get(DataComponents.EQUIPPABLE);

        if (boots == null || leggings == null || chestplate == null || helmet == null) return false;

        return boots.assetId().get().equals(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL.assetId()) &&
                leggings.assetId().get().equals(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL.assetId()) &&
                chestplate.assetId().get().equals(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL.assetId()) &&
                helmet.assetId().get().equals(ModArmorMaterials.PLASTIC_ARMOR_MATERIAL.assetId());
    }

    private boolean hasFullSuitOfArmorOn(Player player) {
        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);
        ItemStack leggings = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack chestplate = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack helmet = player.getItemBySlot(EquipmentSlot.HEAD);

        return !boots.isEmpty() && !leggings.isEmpty() && !chestplate.isEmpty() && !helmet.isEmpty();
    }
}