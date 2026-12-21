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

	public static final ResourceKey<Item> BEDROCK_HELMET = create("bedrock_helmet");
	public static final ResourceKey<Item> BEDROCK_CHESTPLATE = create("bedrock_chestplate");
	public static final ResourceKey<Item> BEDROCK_LEGGINGS = create("bedrock_leggings");
	public static final ResourceKey<Item> BEDROCK_BOOTS = create("bedrock_boots");

	public static final ResourceKey<Item> MULTIARMOR_SWORD = create("multiarmor_sword");
	public static final ResourceKey<Item> MULTIARMOR_PICKAXE = create("multiarmor_pickaxe");
	public static final ResourceKey<Item> MULTIARMOR_AXE = create("multiarmor_axe");
	public static final ResourceKey<Item> MULTIARMOR_SHOVEL = create("multiarmor_shovel");
	public static final ResourceKey<Item> MULTIARMOR_HOE = create("multiarmor_hoe");

	public static final ResourceKey<Item> FIRE_SWORD = create("fire_sword");
	public static final ResourceKey<Item> FIRE_PICKAXE = create("fire_pickaxe");
	public static final ResourceKey<Item> FIRE_AXE = create("fire_axe");
	public static final ResourceKey<Item> FIRE_SHOVEL = create("fire_shovel");
	public static final ResourceKey<Item> FIRE_HOE = create("fire_hoe");

	public static final ResourceKey<Item> LAVA_SWORD = create("lava_sword");
	public static final ResourceKey<Item> LAVA_PICKAXE = create("lava_pickaxe");
	public static final ResourceKey<Item> LAVA_AXE = create("lava_axe");
	public static final ResourceKey<Item> LAVA_SHOVEL = create("lava_shovel");
	public static final ResourceKey<Item> LAVA_HOE = create("lava_hoe");

	public static final ResourceKey<Item> ICE_SWORD = create("ice_sword");
	public static final ResourceKey<Item> ICE_PICKAXE = create("ice_pickaxe");
	public static final ResourceKey<Item> ICE_AXE = create("ice_axe");
	public static final ResourceKey<Item> ICE_SHOVEL = create("ice_shovel");
	public static final ResourceKey<Item> ICE_HOE = create("ice_hoe");

	public static final ResourceKey<Item> EMERALD_SWORD = create("emerald_sword");
	public static final ResourceKey<Item> EMERALD_PICKAXE = create("emerald_pickaxe");
	public static final ResourceKey<Item> EMERALD_AXE = create("emerald_axe");
	public static final ResourceKey<Item> EMERALD_SHOVEL = create("emerald_shovel");
	public static final ResourceKey<Item> EMERALD_HOE = create("emerald_hoe");

	public static final ResourceKey<Item> BEDROCK_SWORD = create("bedrock_sword");
	public static final ResourceKey<Item> BEDROCK_PICKAXE = create("bedrock_pickaxe");
	public static final ResourceKey<Item> BEDROCK_AXE = create("bedrock_axe");
	public static final ResourceKey<Item> BEDROCK_SHOVEL = create("bedrock_shovel");
	public static final ResourceKey<Item> BEDROCK_HOE = create("bedrock_hoe");
}
