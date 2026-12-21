package com.multiarmor.item.tool;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

import com.multiarmor.MultiArmorMod;
import com.multiarmor.item.armor.ModArmorMaterials;

/**
 * Holds all the {@link ToolMaterial} definitions used by MultiArmor's tools (sword,
 * pickaxe, axe, shovel, hoe). Mirrors the themed sets defined in {@link ModArmorMaterials}
 * and reuses the same repair item tags.
 */
public final class ModToolMaterials {
	private ModToolMaterials() {
	}

	/**
	 * All MultiArmor tools are strong enough to mine anything (like Netherite), so they
	 * share one empty "incorrect blocks" tag - nothing is ever incorrect for them.
	 */
	public static final TagKey<Block> INCORRECT_FOR_MULTIARMOR_TOOL = TagKey.create(Registries.BLOCK,
			Identifier.fromNamespaceAndPath(MultiArmorMod.MOD_ID, "incorrect_for_multiarmor_tool"));

	public static final ToolMaterial MULTIARMOR = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			1800,
			7.0F,
			3.0F,
			12,
			ModArmorMaterials.REPAIRS_MULTIARMOR
	);

	public static final ToolMaterial FIRE = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			1900,
			7.5F,
			3.25F,
			14,
			ModArmorMaterials.REPAIRS_FIRE_ARMOR
	);

	public static final ToolMaterial LAVA = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			2000,
			8.5F,
			4.0F,
			16,
			ModArmorMaterials.REPAIRS_LAVA_ARMOR
	);

	public static final ToolMaterial ICE = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			1900,
			7.5F,
			3.25F,
			14,
			ModArmorMaterials.REPAIRS_ICE_ARMOR
	);

	public static final ToolMaterial EMERALD = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			2100,
			9.0F,
			4.25F,
			18,
			ModArmorMaterials.REPAIRS_EMERALD_ARMOR
	);

	public static final ToolMaterial BEDROCK = new ToolMaterial(
			INCORRECT_FOR_MULTIARMOR_TOOL,
			2500,
			10.0F,
			5.0F,
			20,
			ModArmorMaterials.REPAIRS_BEDROCK_ARMOR
	);
}
