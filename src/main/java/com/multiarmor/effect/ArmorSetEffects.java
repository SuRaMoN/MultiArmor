package com.multiarmor.effect;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import com.multiarmor.item.ModItems;

/**
 * Applies the passive "set bonus" effects granted by MultiArmor's themed armor sets
 * while they are being worn. Re-applied every tick so the effect never runs out as
 * long as the armor stays equipped.
 */
public final class ArmorSetEffects {
	private static final int REFRESH_DURATION = 220; // slightly more than 1 tick-batch worth of seconds

	private ArmorSetEffects() {
	}

	public static void initialize() {
		ServerTickEvents.END_SERVER_TICK.register(ArmorSetEffects::onServerTick);
	}

	private static void onServerTick(MinecraftServer server) {
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			int firePieces = countPieces(player, ModItems.FIRE_HELMET, ModItems.FIRE_CHESTPLATE, ModItems.FIRE_LEGGINGS, ModItems.FIRE_BOOTS);
			int lavaPieces = countPieces(player, ModItems.LAVA_HELMET, ModItems.LAVA_CHESTPLATE, ModItems.LAVA_LEGGINGS, ModItems.LAVA_BOOTS);
			int icePieces = countPieces(player, ModItems.ICE_HELMET, ModItems.ICE_CHESTPLATE, ModItems.ICE_LEGGINGS, ModItems.ICE_BOOTS);
			int emeraldPieces = countPieces(player, ModItems.EMERALD_HELMET, ModItems.EMERALD_CHESTPLATE, ModItems.EMERALD_LEGGINGS, ModItems.EMERALD_BOOTS);
			int bedrockPieces = countPieces(player, ModItems.BEDROCK_HELMET, ModItems.BEDROCK_CHESTPLATE, ModItems.BEDROCK_LEGGINGS, ModItems.BEDROCK_BOOTS);

			if (firePieces > 0 || lavaPieces > 0) {
				give(player, MobEffects.FIRE_RESISTANCE, 0);
			}

			if (lavaPieces == 4) {
				give(player, MobEffects.STRENGTH, 0);
			}

			if (icePieces > 0) {
				give(player, MobEffects.WATER_BREATHING, 0);
			}

			if (emeraldPieces > 0) {
				give(player, MobEffects.LUCK, 1);
			}

			if (emeraldPieces == 4) {
				give(player, MobEffects.ABSORPTION, 0);
			}

			if (bedrockPieces > 0) {
				give(player, MobEffects.RESISTANCE, 0);
			}

			if (bedrockPieces == 4) {
				give(player, MobEffects.HEALTH_BOOST, 2);
			}
		}
	}

	private static void give(ServerPlayer player, net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect, int amplifier) {
		player.addEffect(new MobEffectInstance(effect, REFRESH_DURATION, amplifier, true, false, false));
	}

	private static int countPieces(ServerPlayer player, Item helmet, Item chestplate, Item leggings, Item boots) {
		int count = 0;
		count += matches(player, EquipmentSlot.HEAD, helmet);
		count += matches(player, EquipmentSlot.CHEST, chestplate);
		count += matches(player, EquipmentSlot.LEGS, leggings);
		count += matches(player, EquipmentSlot.FEET, boots);
		return count;
	}

	private static int matches(ServerPlayer player, EquipmentSlot slot, Item item) {
		ItemStack stack = player.getItemBySlot(slot);
		return stack.is(item) ? 1 : 0;
	}
}
