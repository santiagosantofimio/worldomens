package dev.santiagosantofimio.worldomens.util;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class Particles {
	private Particles() {
	}

	public static <T extends ParticleOptions> void farAway(ServerLevel level, T particle, double x, double y, double z, int count,
			double spreadX, double spreadY, double spreadZ, double speed) {
		for (ServerPlayer player : level.players()) {
			level.sendParticles(player, particle, true, x, y, z, count, spreadX, spreadY, spreadZ, speed);
		}
	}
}
