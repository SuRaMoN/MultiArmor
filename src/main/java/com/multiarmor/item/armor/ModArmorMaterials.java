package com.multiarmor.item.armor;

import java.util.Map;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import com.multiarmor.MultiArmorMod;

/**
 * Holds all the {@link ArmorMaterial} definitions used by MultiArmor.
 * <p>
 * There's one base material (plain MultiArmor) and one themed material for every
 * "upgrade" that can be crafted by combining a MultiArmor piece with a special item
 * (see the shapeless recipes in {@code data/multiarmor/recipe/}).
 */
public final class ModArmorMaterials {
	private ModArmorMaterials() {
	}

	private static ResourceKey<EquipmentAsset> assetKey(String name) {
		return ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MultiArmorMod.MOD_ID, name));
	}

	private static TagKey<Item> repairTag(String name) {
		return TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(MultiArmorMod.MOD_ID, name));
	}

	// ---------------------------------------------------------------------
	// Base MultiArmor - the starting set, crafted from MultiArmor Ingots.
	// ---------------------------------------------------------------------
	public static final int MULTIARMOR_BASE_DURABILITY = 42;
	public static final TagKey<Item> REPAIRS_MULTIARMOR = repairTag("repairs_multiarmor");
	public static final ResourceKey<EquipmentAsset> MULTIARMOR_KEY = assetKey("multiarmor");
	public static final ArmorMaterial MULTIARMOR = new ArmorMaterial(
			MULTIARMOR_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 3,
					ArmorType.CHESTPLATE, 8,
					ArmorType.LEGGINGS, 6,
					ArmorType.BOOTS, 3
			),
			12,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			2.5F,
			0.05F,
			REPAIRS_MULTIARMOR,
			MULTIARMOR_KEY
	);

	// ---------------------------------------------------------------------
	// Fire Armor - upgraded from MultiArmor using Flint and Steel.
	// Grants Fire Resistance while worn.
	// ---------------------------------------------------------------------
	public static final int FIRE_BASE_DURABILITY = 45;
	public static final TagKey<Item> REPAIRS_FIRE_ARMOR = repairTag("repairs_fire_armor");
	public static final ResourceKey<EquipmentAsset> FIRE_KEY = assetKey("fire");
	public static final ArmorMaterial FIRE_ARMOR = new ArmorMaterial(
			FIRE_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 3,
					ArmorType.CHESTPLATE, 8,
					ArmorType.LEGGINGS, 6,
					ArmorType.BOOTS, 3
			),
			14,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			2.75F,
			0.05F,
			REPAIRS_FIRE_ARMOR,
			FIRE_KEY
	);

	// ---------------------------------------------------------------------
	// Lava Armor - upgraded from MultiArmor using a Lava Bucket.
	// Grants Fire Resistance while worn, and Strength while wearing the full set.
	// ---------------------------------------------------------------------
	public static final int LAVA_BASE_DURABILITY = 48;
	public static final TagKey<Item> REPAIRS_LAVA_ARMOR = repairTag("repairs_lava_armor");
	public static final ResourceKey<EquipmentAsset> LAVA_KEY = assetKey("lava");
	public static final ArmorMaterial LAVA_ARMOR = new ArmorMaterial(
			LAVA_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 3,
					ArmorType.CHESTPLATE, 9,
					ArmorType.LEGGINGS, 6,
					ArmorType.BOOTS, 3
			),
			16,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			3.0F,
			0.1F,
			REPAIRS_LAVA_ARMOR,
			LAVA_KEY
	);

	// ---------------------------------------------------------------------
	// Ice Armor - upgraded from MultiArmor using a Water Bucket.
	// Grants Water Breathing while worn.
	// ---------------------------------------------------------------------
	public static final int ICE_BASE_DURABILITY = 45;
	public static final TagKey<Item> REPAIRS_ICE_ARMOR = repairTag("repairs_ice_armor");
	public static final ResourceKey<EquipmentAsset> ICE_KEY = assetKey("ice");
	public static final ArmorMaterial ICE_ARMOR = new ArmorMaterial(
			ICE_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 3,
					ArmorType.CHESTPLATE, 8,
					ArmorType.LEGGINGS, 6,
					ArmorType.BOOTS, 3
			),
			14,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			2.75F,
			0.05F,
			REPAIRS_ICE_ARMOR,
			ICE_KEY
	);

	// ---------------------------------------------------------------------
	// Emerald Armor - upgraded from MultiArmor using an Emerald.
	// Grants Luck while worn, and Absorption while wearing the full set.
	// ---------------------------------------------------------------------
	public static final int EMERALD_BASE_DURABILITY = 50;
	public static final TagKey<Item> REPAIRS_EMERALD_ARMOR = repairTag("repairs_emerald_armor");
	public static final ResourceKey<EquipmentAsset> EMERALD_KEY = assetKey("emerald");
	public static final ArmorMaterial EMERALD_ARMOR = new ArmorMaterial(
			EMERALD_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 4,
					ArmorType.CHESTPLATE, 9,
					ArmorType.LEGGINGS, 7,
					ArmorType.BOOTS, 4
			),
			18,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			3.25F,
			0.1F,
			REPAIRS_EMERALD_ARMOR,
			EMERALD_KEY
	);

	// ---------------------------------------------------------------------
	// Bedrock Armor - upgraded from MultiArmor using Bedrock.
	// Grants Resistance while worn, and Health Boost while wearing the full set.
	// ---------------------------------------------------------------------
	public static final int BEDROCK_BASE_DURABILITY = 60;
	public static final TagKey<Item> REPAIRS_BEDROCK_ARMOR = repairTag("repairs_bedrock_armor");
	public static final ResourceKey<EquipmentAsset> BEDROCK_KEY = assetKey("bedrock");
	public static final ArmorMaterial BEDROCK_ARMOR = new ArmorMaterial(
			BEDROCK_BASE_DURABILITY,
			Map.of(
					ArmorType.HELMET, 4,
					ArmorType.CHESTPLATE, 10,
					ArmorType.LEGGINGS, 8,
					ArmorType.BOOTS, 4
			),
			20,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			4.0F,
			0.15F,
			REPAIRS_BEDROCK_ARMOR,
			BEDROCK_KEY
	);
}
