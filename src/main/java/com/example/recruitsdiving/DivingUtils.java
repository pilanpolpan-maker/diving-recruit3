package com.example.recruitsdiving;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class DivingUtils {

    private static final ResourceLocation COPPER_BACKTANK = ResourceLocation.fromNamespaceAndPath("create", "copper_backtank");
    private static final ResourceLocation NETHERITE_BACKTANK = ResourceLocation.fromNamespaceAndPath("create", "netherite_backtank");
    private static final ResourceLocation COPPER_HELMET = ResourceLocation.fromNamespaceAndPath("create", "copper_diving_helmet");
    private static final ResourceLocation NETHERITE_HELMET = ResourceLocation.fromNamespaceAndPath("create", "netherite_diving_helmet");
    private static final ResourceLocation COPPER_BOOTS = ResourceLocation.fromNamespaceAndPath("create", "copper_diving_boots");
    private static final ResourceLocation NETHERITE_BOOTS = ResourceLocation.fromNamespaceAndPath("create", "netherite_diving_boots");

    private static boolean isItem(ItemStack stack, ResourceLocation id) {
        if (stack.isEmpty()) return false;
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.equals(itemId);
    }

    public static boolean hasBacktank(LivingEntity entity) {
        ItemStack chest = entity.getItemBySlot(EquipmentSlot.CHEST);
        return isItem(chest, COPPER_BACKTANK) || isItem(chest, NETHERITE_BACKTANK);
    }

    public static boolean hasDivingHelmet(LivingEntity entity) {
        ItemStack head = entity.getItemBySlot(EquipmentSlot.HEAD);
        return isItem(head, COPPER_HELMET) || isItem(head, NETHERITE_HELMET);
    }

    public static boolean hasDivingBoots(LivingEntity entity) {
        ItemStack feet = entity.getItemBySlot(EquipmentSlot.FEET);
        return isItem(feet, COPPER_BOOTS) || isItem(feet, NETHERITE_BOOTS);
    }

    public static boolean shouldSwimLikeDrowned(LivingEntity entity) {
        return hasBacktank(entity) && hasDivingHelmet(entity) && !hasDivingBoots(entity);
    }

    public static boolean shouldWalkUnderwater(LivingEntity entity) {
        return hasBacktank(entity) && hasDivingHelmet(entity) && hasDivingBoots(entity);
    }

    public static boolean hasDivingGear(LivingEntity entity) {
        return hasBacktank(entity) && hasDivingHelmet(entity);
    }
}
