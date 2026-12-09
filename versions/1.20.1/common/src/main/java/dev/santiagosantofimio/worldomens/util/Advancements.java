package dev.santiagosantofimio.worldomens.util;

import dev.santiagosantofimio.worldomens.WorldOmensMod;
import net.minecraft.advancements.Advancement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public final class Advancements {
	public static final String CRITERION = "done";

	private Advancements() {
	}

	public static void award(ServerPlayer player, String id) {
		Advancement holder = player.level().getServer().getAdvancements().getAdvancement(new ResourceLocation(WorldOmensMod.MOD_ID, id));
		if (holder != null) {
			player.getAdvancements().award(holder, CRITERION);
		}
	}

	public static boolean has(ServerPlayer player, String id) {
		Advancement holder = player.level().getServer().getAdvancements().getAdvancement(new ResourceLocation(WorldOmensMod.MOD_ID, id));
		return holder != null && player.getAdvancements().getOrStartProgress(holder).isDone();
	}
}
