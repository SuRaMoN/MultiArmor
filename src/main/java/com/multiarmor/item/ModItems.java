package com.multiarmor.item;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import com.multiarmor.item.armor.ModArmorMaterials;

/**
 * Registers every item added by MultiArmor: the base ingot and all five armor sets.
 */
public final class ModItems {
	private ModItems() {
	}

	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		Item item = itemFactory.apply(settings.setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);
		return item;
	}

	/**
	 * Registers one piece of a themed armor set. Every MultiArmor armor piece glows
	 * with an enchantment-like shimmer, regardless of whether it's actually enchanted.
	 */
	private static Item armorPiece(ResourceKey<Item> itemKey, ArmorMaterial material, ArmorType type, int baseDurability) {
		return register(itemKey, Item::new, new Item.Properties()
				.humanoidArmor(material, type)
				.durability(type.getDurability(baseDurability))
				.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	// The base resource used to craft the starting MultiArmor set.
	public static final Item MULTIARMOR_INGOT = register(ModItemIds.MULTIARMOR_INGOT, Item::new, new Item.Properties());

	// ---- Base MultiArmor ----
	public static final Item MULTIARMOR_HELMET = armorPiece(ModItemIds.MULTIARMOR_HELMET, ModArmorMaterials.MULTIARMOR, ArmorType.HELMET, ModArmorMaterials.MULTIARMOR_BASE_DURABILITY);
	public static final Item MULTIARMOR_CHESTPLATE = armorPiece(ModItemIds.MULTIARMOR_CHESTPLATE, ModArmorMaterials.MULTIARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.MULTIARMOR_BASE_DURABILITY);
	public static final Item MULTIARMOR_LEGGINGS = armorPiece(ModItemIds.MULTIARMOR_LEGGINGS, ModArmorMaterials.MULTIARMOR, ArmorType.LEGGINGS, ModArmorMaterials.MULTIARMOR_BASE_DURABILITY);
	public static final Item MULTIARMOR_BOOTS = armorPiece(ModItemIds.MULTIARMOR_BOOTS, ModArmorMaterials.MULTIARMOR, ArmorType.BOOTS, ModArmorMaterials.MULTIARMOR_BASE_DURABILITY);

	// ---- Fire Armor (MultiArmor + Flint and Steel) ----
	public static final Item FIRE_HELMET = armorPiece(ModItemIds.FIRE_HELMET, ModArmorMaterials.FIRE_ARMOR, ArmorType.HELMET, ModArmorMaterials.FIRE_BASE_DURABILITY);
	public static final Item FIRE_CHESTPLATE = armorPiece(ModItemIds.FIRE_CHESTPLATE, ModArmorMaterials.FIRE_ARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.FIRE_BASE_DURABILITY);
	public static final Item FIRE_LEGGINGS = armorPiece(ModItemIds.FIRE_LEGGINGS, ModArmorMaterials.FIRE_ARMOR, ArmorType.LEGGINGS, ModArmorMaterials.FIRE_BASE_DURABILITY);
	public static final Item FIRE_BOOTS = armorPiece(ModItemIds.FIRE_BOOTS, ModArmorMaterials.FIRE_ARMOR, ArmorType.BOOTS, ModArmorMaterials.FIRE_BASE_DURABILITY);

	// ---- Lava Armor (MultiArmor + Lava Bucket) ----
	public static final Item LAVA_HELMET = armorPiece(ModItemIds.LAVA_HELMET, ModArmorMaterials.LAVA_ARMOR, ArmorType.HELMET, ModArmorMaterials.LAVA_BASE_DURABILITY);
	public static final Item LAVA_CHESTPLATE = armorPiece(ModItemIds.LAVA_CHESTPLATE, ModArmorMaterials.LAVA_ARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.LAVA_BASE_DURABILITY);
	public static final Item LAVA_LEGGINGS = armorPiece(ModItemIds.LAVA_LEGGINGS, ModArmorMaterials.LAVA_ARMOR, ArmorType.LEGGINGS, ModArmorMaterials.LAVA_BASE_DURABILITY);
	public static final Item LAVA_BOOTS = armorPiece(ModItemIds.LAVA_BOOTS, ModArmorMaterials.LAVA_ARMOR, ArmorType.BOOTS, ModArmorMaterials.LAVA_BASE_DURABILITY);

	// ---- Ice Armor (MultiArmor + Water Bucket) ----
	public static final Item ICE_HELMET = armorPiece(ModItemIds.ICE_HELMET, ModArmorMaterials.ICE_ARMOR, ArmorType.HELMET, ModArmorMaterials.ICE_BASE_DURABILITY);
	public static final Item ICE_CHESTPLATE = armorPiece(ModItemIds.ICE_CHESTPLATE, ModArmorMaterials.ICE_ARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.ICE_BASE_DURABILITY);
	public static final Item ICE_LEGGINGS = armorPiece(ModItemIds.ICE_LEGGINGS, ModArmorMaterials.ICE_ARMOR, ArmorType.LEGGINGS, ModArmorMaterials.ICE_BASE_DURABILITY);
	public static final Item ICE_BOOTS = armorPiece(ModItemIds.ICE_BOOTS, ModArmorMaterials.ICE_ARMOR, ArmorType.BOOTS, ModArmorMaterials.ICE_BASE_DURABILITY);

	// ---- Emerald Armor (MultiArmor + Emerald) ----
	public static final Item EMERALD_HELMET = armorPiece(ModItemIds.EMERALD_HELMET, ModArmorMaterials.EMERALD_ARMOR, ArmorType.HELMET, ModArmorMaterials.EMERALD_BASE_DURABILITY);
	public static final Item EMERALD_CHESTPLATE = armorPiece(ModItemIds.EMERALD_CHESTPLATE, ModArmorMaterials.EMERALD_ARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.EMERALD_BASE_DURABILITY);
	public static final Item EMERALD_LEGGINGS = armorPiece(ModItemIds.EMERALD_LEGGINGS, ModArmorMaterials.EMERALD_ARMOR, ArmorType.LEGGINGS, ModArmorMaterials.EMERALD_BASE_DURABILITY);
	public static final Item EMERALD_BOOTS = armorPiece(ModItemIds.EMERALD_BOOTS, ModArmorMaterials.EMERALD_ARMOR, ArmorType.BOOTS, ModArmorMaterials.EMERALD_BASE_DURABILITY);

	// ---- Bedrock Armor (MultiArmor + Bedrock) ----
	public static final Item BEDROCK_HELMET = armorPiece(ModItemIds.BEDROCK_HELMET, ModArmorMaterials.BEDROCK_ARMOR, ArmorType.HELMET, ModArmorMaterials.BEDROCK_BASE_DURABILITY);
	public static final Item BEDROCK_CHESTPLATE = armorPiece(ModItemIds.BEDROCK_CHESTPLATE, ModArmorMaterials.BEDROCK_ARMOR, ArmorType.CHESTPLATE, ModArmorMaterials.BEDROCK_BASE_DURABILITY);
	public static final Item BEDROCK_LEGGINGS = armorPiece(ModItemIds.BEDROCK_LEGGINGS, ModArmorMaterials.BEDROCK_ARMOR, ArmorType.LEGGINGS, ModArmorMaterials.BEDROCK_BASE_DURABILITY);
	public static final Item BEDROCK_BOOTS = armorPiece(ModItemIds.BEDROCK_BOOTS, ModArmorMaterials.BEDROCK_ARMOR, ArmorType.BOOTS, ModArmorMaterials.BEDROCK_BASE_DURABILITY);

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register(tab -> tab.accept(MULTIARMOR_INGOT));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
			tab.accept(MULTIARMOR_HELMET);
			tab.accept(MULTIARMOR_CHESTPLATE);
			tab.accept(MULTIARMOR_LEGGINGS);
			tab.accept(MULTIARMOR_BOOTS);

			tab.accept(FIRE_HELMET);
			tab.accept(FIRE_CHESTPLATE);
			tab.accept(FIRE_LEGGINGS);
			tab.accept(FIRE_BOOTS);

			tab.accept(LAVA_HELMET);
			tab.accept(LAVA_CHESTPLATE);
			tab.accept(LAVA_LEGGINGS);
			tab.accept(LAVA_BOOTS);

			tab.accept(ICE_HELMET);
			tab.accept(ICE_CHESTPLATE);
			tab.accept(ICE_LEGGINGS);
			tab.accept(ICE_BOOTS);

			tab.accept(EMERALD_HELMET);
			tab.accept(EMERALD_CHESTPLATE);
			tab.accept(EMERALD_LEGGINGS);
			tab.accept(EMERALD_BOOTS);

			tab.accept(BEDROCK_HELMET);
			tab.accept(BEDROCK_CHESTPLATE);
			tab.accept(BEDROCK_LEGGINGS);
			tab.accept(BEDROCK_BOOTS);
		});
	}
}
