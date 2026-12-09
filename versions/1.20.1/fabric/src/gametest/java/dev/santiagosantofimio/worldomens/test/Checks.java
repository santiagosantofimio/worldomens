package dev.santiagosantofimio.worldomens.test;

import java.util.List;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.AABB;

final class Checks {
	private static final BlockPos FAR_CORNER = new BlockPos(8, 8, 8);

	private Checks() {
	}

	static <T> void equal(GameTestHelper helper, T actual, T expected, String name) {
		helper.assertTrue(Objects.equals(actual, expected), name + ": expected " + expected + ", got " + actual);
	}

	static void discardItems(GameTestHelper helper) {
		entities(helper, EntityType.ITEM).forEach(Entity::discard);
	}

	static <T extends Entity> List<T> entities(GameTestHelper helper, EntityType<T> type) {
		AABB bounds = new AABB(helper.absolutePos(BlockPos.ZERO), helper.absolutePos(FAR_CORNER)).inflate(1.0);
		return List.copyOf(helper.getLevel().getEntities(type, bounds, Entity::isAlive));
	}
}
