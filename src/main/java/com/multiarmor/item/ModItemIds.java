package com.multiarmor.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import com.multiarmor.MultiArmorMod;

/**
 * Holds a {@link ResourceKey} for every item registered by MultiArmor.
 */
public final class ModItemIds {
	private ModItemIds() {
	}

	public static ResourceKey<Item> create(String name) {
		return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MultiArmorMod.MOD_ID, name));
	}

	public static final ResourceKey<Item> MULTIARMOR_INGOT = create("multiarmor_ingot");

	public static final ResourceKey<Item> MULTIARMOR_HELMET = create("multiarmor_helmet");
	public static final ResourceKey<Item> MULTIARMOR_CHESTPLATE = create("multiarmor_chestplate");
	public static final ResourceKey<Item> MULTIARMOR_LEGGINGS = create("multiarmor_leggings");
	public static final ResourceKey<Item> MULTIARMOR_BOOTS = create("multiarmor_boots");

	public static final ResourceKey<Item> FIRE_HELMET = create("fire_helmet");
	public static final ResourceKey<Item> FIRE_CHESTPLATE = create("fire_chestplate");
	public static final ResourceKey<Item> FIRE_LEGGINGS = create("fire_leggings");
	public static final ResourceKey<Item> FIRE_BOOTS = create("fire_boots");

	public static final ResourceKey<Item> LAVA_HELMET = create("lava_helmet");
	public static final ResourceKey<Item> LAVA_CHESTPLATE = create("lava_chestplate");
	public static final ResourceKey<Item> LAVA_LEGGINGS = create("lava_leggings");
	public static final ResourceKey<Item> LAVA_BOOTS = create("lava_boots");

	public static final ResourceKey<Item> ICE_HELMET = create("ice_helmet");
	public static final ResourceKey<Item> ICE_CHESTPLATE = create("ice_chestplate");
	public static final ResourceKey<Item> ICE_LEGGINGS = create("ice_leggings");
	public static final ResourceKey<Item> ICE_BOOTS = create("ice_boots");

	public static final ResourceKey<Item> EMERALD_HELMET = create("emerald_helmet");
	public static final ResourceKey<Item> EMERALD_CHESTPLATE = create("emerald_chestplate");
	public static final ResourceKey<Item> EMERALD_LEGGINGS = create("emerald_leggings");
	public static final ResourceKey<Item> EMERALD_BOOTS = create("emerald_boots");
}
