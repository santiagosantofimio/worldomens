package dev.santiagosantofimio.worldomens.util;

import net.minecraft.nbt.CompoundTag;

public final class Nbt {
	private Nbt() {
	}

	public static int getIntOr(CompoundTag tag, String key, int fallback) {
		return tag.contains(key) ? tag.getInt(key) : fallback;
	}

	public static long getLongOr(CompoundTag tag, String key, long fallback) {
		return tag.contains(key) ? tag.getLong(key) : fallback;
	}

	public static boolean getBooleanOr(CompoundTag tag, String key, boolean fallback) {
		return tag.contains(key) ? tag.getBoolean(key) : fallback;
	}

	public static String getStringOr(CompoundTag tag, String key, String fallback) {
		return tag.contains(key) ? tag.getString(key) : fallback;
	}

	public static CompoundTag getCompoundOrEmpty(CompoundTag tag, String key) {
		return tag.getCompound(key);
	}
}
