package com.multiarmor.item.tool;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import com.multiarmor.item.ModItemIds;
import com.multiarmor.item.ModItems;

/**
 * Registers all the tools added by MultiArmor: a sword, pickaxe, axe, shovel and hoe
 * for every themed set (base MultiArmor + Fire/Lava/Ice/Emerald). Just like the armor,
 * every tool glows with a permanent enchantment shimmer.
 */
public final class ModTools {
	private ModTools() {
	}

	private static Item sword(ResourceKey<Item> itemKey, ToolMaterial material) {
		return ModItems.register(itemKey, Item::new, new Item.Properties()
				.sword(material, 3.0F, -2.4F)
				.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	private static Item pickaxe(ResourceKey<Item> itemKey, ToolMaterial material) {
		return ModItems.register(itemKey, Item::new, new Item.Properties()
				.pickaxe(material, 1.0F, -2.8F)
				.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	private static Item axe(ResourceKey<Item> itemKey, ToolMaterial material) {
		return ModItems.register(itemKey, settings -> new AxeItem(material, 5.0F, -3.0F, settings),
				new Item.Properties()
						.axe(material, 5.0F, -3.0F)
						.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	private static Item shovel(ResourceKey<Item> itemKey, ToolMaterial material) {
		return ModItems.register(itemKey, settings -> new ShovelItem(material, 1.5F, -3.0F, settings),
				new Item.Properties()
						.shovel(material, 1.5F, -3.0F)
						.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	private static Item hoe(ResourceKey<Item> itemKey, ToolMaterial material) {
		return ModItems.register(itemKey, settings -> new HoeItem(material, 0.0F, -1.0F, settings),
				new Item.Properties()
						.hoe(material, 0.0F, -1.0F)
						.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
	}

	// ---- Base MultiArmor tools ----
	public static final Item MULTIARMOR_SWORD = sword(ModItemIds.MULTIARMOR_SWORD, ModToolMaterials.MULTIARMOR);
	public static final Item MULTIARMOR_PICKAXE = pickaxe(ModItemIds.MULTIARMOR_PICKAXE, ModToolMaterials.MULTIARMOR);
	public static final Item MULTIARMOR_AXE = axe(ModItemIds.MULTIARMOR_AXE, ModToolMaterials.MULTIARMOR);
	public static final Item MULTIARMOR_SHOVEL = shovel(ModItemIds.MULTIARMOR_SHOVEL, ModToolMaterials.MULTIARMOR);
	public static final Item MULTIARMOR_HOE = hoe(ModItemIds.MULTIARMOR_HOE, ModToolMaterials.MULTIARMOR);

	// ---- Fire tools (MultiArmor tool + Flint and Steel) ----
	public static final Item FIRE_SWORD = sword(ModItemIds.FIRE_SWORD, ModToolMaterials.FIRE);
	public static final Item FIRE_PICKAXE = pickaxe(ModItemIds.FIRE_PICKAXE, ModToolMaterials.FIRE);
	public static final Item FIRE_AXE = axe(ModItemIds.FIRE_AXE, ModToolMaterials.FIRE);
	public static final Item FIRE_SHOVEL = shovel(ModItemIds.FIRE_SHOVEL, ModToolMaterials.FIRE);
	public static final Item FIRE_HOE = hoe(ModItemIds.FIRE_HOE, ModToolMaterials.FIRE);

	// ---- Lava tools (MultiArmor tool + Lava Bucket) ----
	public static final Item LAVA_SWORD = sword(ModItemIds.LAVA_SWORD, ModToolMaterials.LAVA);
	public static final Item LAVA_PICKAXE = pickaxe(ModItemIds.LAVA_PICKAXE, ModToolMaterials.LAVA);
	public static final Item LAVA_AXE = axe(ModItemIds.LAVA_AXE, ModToolMaterials.LAVA);
	public static final Item LAVA_SHOVEL = shovel(ModItemIds.LAVA_SHOVEL, ModToolMaterials.LAVA);
	public static final Item LAVA_HOE = hoe(ModItemIds.LAVA_HOE, ModToolMaterials.LAVA);

	// ---- Ice tools (MultiArmor tool + Water Bucket) ----
	public static final Item ICE_SWORD = sword(ModItemIds.ICE_SWORD, ModToolMaterials.ICE);
	public static final Item ICE_PICKAXE = pickaxe(ModItemIds.ICE_PICKAXE, ModToolMaterials.ICE);
	public static final Item ICE_AXE = axe(ModItemIds.ICE_AXE, ModToolMaterials.ICE);
	public static final Item ICE_SHOVEL = shovel(ModItemIds.ICE_SHOVEL, ModToolMaterials.ICE);
	public static final Item ICE_HOE = hoe(ModItemIds.ICE_HOE, ModToolMaterials.ICE);

	// ---- Emerald tools (MultiArmor tool + Emerald) ----
	public static final Item EMERALD_SWORD = sword(ModItemIds.EMERALD_SWORD, ModToolMaterials.EMERALD);
	public static final Item EMERALD_PICKAXE = pickaxe(ModItemIds.EMERALD_PICKAXE, ModToolMaterials.EMERALD);
	public static final Item EMERALD_AXE = axe(ModItemIds.EMERALD_AXE, ModToolMaterials.EMERALD);
	public static final Item EMERALD_SHOVEL = shovel(ModItemIds.EMERALD_SHOVEL, ModToolMaterials.EMERALD);
	public static final Item EMERALD_HOE = hoe(ModItemIds.EMERALD_HOE, ModToolMaterials.EMERALD);

	// ---- Bedrock tools (MultiArmor tool + Bedrock) ----
	public static final Item BEDROCK_SWORD = sword(ModItemIds.BEDROCK_SWORD, ModToolMaterials.BEDROCK);
	public static final Item BEDROCK_PICKAXE = pickaxe(ModItemIds.BEDROCK_PICKAXE, ModToolMaterials.BEDROCK);
	public static final Item BEDROCK_AXE = axe(ModItemIds.BEDROCK_AXE, ModToolMaterials.BEDROCK);
	public static final Item BEDROCK_SHOVEL = shovel(ModItemIds.BEDROCK_SHOVEL, ModToolMaterials.BEDROCK);
	public static final Item BEDROCK_HOE = hoe(ModItemIds.BEDROCK_HOE, ModToolMaterials.BEDROCK);

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
			tab.accept(MULTIARMOR_SWORD);
			tab.accept(FIRE_SWORD);
			tab.accept(LAVA_SWORD);
			tab.accept(ICE_SWORD);
			tab.accept(EMERALD_SWORD);
			tab.accept(BEDROCK_SWORD);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tab -> {
			tab.accept(MULTIARMOR_PICKAXE);
			tab.accept(MULTIARMOR_AXE);
			tab.accept(MULTIARMOR_SHOVEL);
			tab.accept(MULTIARMOR_HOE);

			tab.accept(FIRE_PICKAXE);
			tab.accept(FIRE_AXE);
			tab.accept(FIRE_SHOVEL);
			tab.accept(FIRE_HOE);

			tab.accept(LAVA_PICKAXE);
			tab.accept(LAVA_AXE);
			tab.accept(LAVA_SHOVEL);
			tab.accept(LAVA_HOE);

			tab.accept(ICE_PICKAXE);
			tab.accept(ICE_AXE);
			tab.accept(ICE_SHOVEL);
			tab.accept(ICE_HOE);

			tab.accept(EMERALD_PICKAXE);
			tab.accept(EMERALD_AXE);
			tab.accept(EMERALD_SHOVEL);
			tab.accept(EMERALD_HOE);

			tab.accept(BEDROCK_PICKAXE);
			tab.accept(BEDROCK_AXE);
			tab.accept(BEDROCK_SHOVEL);
			tab.accept(BEDROCK_HOE);
		});
	}
}
