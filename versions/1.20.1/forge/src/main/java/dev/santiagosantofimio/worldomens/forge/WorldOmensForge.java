package dev.santiagosantofimio.worldomens.forge;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.worldomens.WorldOmensMod;
import dev.santiagosantofimio.worldomens.command.WorldOmensCommand;
import dev.santiagosantofimio.worldomens.platform.Hooks;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod(WorldOmensMod.MOD_ID)
public final class WorldOmensForge {
	private static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
			DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, WorldOmensMod.MOD_ID);

	static {
		LOOT_MODIFIERS.register("drops", () -> HookLootModifier.CODEC);
	}

	public WorldOmensForge() {
		IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
		LOOT_MODIFIERS.register(modBus);
		if (FMLEnvironment.dist == Dist.CLIENT) {
			WorldOmensForgeClient.register(modBus);
		}
		WorldOmensMod.init();

		IEventBus bus = MinecraftForge.EVENT_BUS;
		bus.addListener((TickEvent.ServerTickEvent event) -> {
			if (event.phase == TickEvent.Phase.END) {
				Hooks.endServerTick(event.getServer());
			}
		});
		bus.addListener((TickEvent.LevelTickEvent event) -> {
			if (event.phase == TickEvent.Phase.END && event.level instanceof ServerLevel level) {
				Hooks.endLevelTick(level);
			}
		});
		bus.addListener((ServerStoppedEvent event) -> Hooks.serverStopped(event.getServer()));
		bus.addListener(EventPriority.LOWEST, (EntityJoinLevelEvent event) -> {
			if (!event.isCanceled() && event.getLevel() instanceof ServerLevel level) {
				Hooks.entityLoad(event.getEntity(), level);
			}
		});
		bus.addListener((LivingAttackEvent event) -> {
			if (!event.getEntity().level().isClientSide()
					&& !Hooks.allowDamage(event.getEntity(), event.getSource(), event.getAmount())) {
				event.setCanceled(true);
			}
		});
		bus.addListener(EventPriority.LOWEST, (LivingDamageEvent event) -> {
			if (!event.isCanceled() && !event.getEntity().level().isClientSide()) {
				Hooks.afterDamage(event.getEntity(), event.getSource(), event.getAmount(), event.getAmount(), false);
			}
		});
		bus.addListener(EventPriority.LOWEST, (LivingDeathEvent event) -> {
			if (!event.isCanceled() && !event.getEntity().level().isClientSide()) {
				Hooks.afterDeath(event.getEntity(), event.getSource());
			}
		});
		bus.addListener((PlayerInteractEvent.RightClickItem event) -> {
			InteractionResult result = Hooks.useItem(event.getEntity(), event.getLevel(), event.getHand());
			if (result != InteractionResult.PASS) {
				event.setCanceled(true);
				event.setCancellationResult(result);
			}
		});
		bus.addListener((PlayerInteractEvent.RightClickBlock event) -> {
			InteractionResult result = Hooks.useBlock(event.getEntity(), event.getLevel(), event.getHand(), event.getHitVec());
			if (result != InteractionResult.PASS) {
				event.setCanceled(true);
				event.setCancellationResult(result);
			}
		});
		bus.addListener((PlayerInteractEvent.EntityInteract event) -> {
			InteractionResult result = Hooks.useEntity(event.getEntity(), event.getLevel(), event.getHand(), event.getTarget(), null);
			if (result != InteractionResult.PASS) {
				event.setCanceled(true);
				event.setCancellationResult(result);
			}
		});
		bus.addListener((BlockEvent.BreakEvent event) -> {
			if (event.getLevel() instanceof Level level && !Hooks.beforeBlockBreak(level, event.getPlayer(), event.getPos(),
					event.getState(), level.getBlockEntity(event.getPos()))) {
				event.setCanceled(true);
			}
		});
		bus.addListener((PlayerSleepInBedEvent event) -> {
			Player.BedSleepingProblem problem = Hooks.allowSleeping(event.getEntity(), event.getPos());
			if (problem != null) {
				event.setResult(problem);
			}
		});
		bus.addListener((PlayerEvent.PlayerLoggedInEvent event) -> {
			if (event.getEntity() instanceof ServerPlayer player) {
				Hooks.playerJoin(player);
			}
		});
		bus.addListener((PlayerEvent.PlayerLoggedOutEvent event) -> {
			if (event.getEntity() instanceof ServerPlayer player) {
				Hooks.playerLeave(player);
			}
		});
		bus.addListener((PlayerEvent.PlayerChangedDimensionEvent event) -> {
			if (event.getEntity() instanceof ServerPlayer player) {
				Hooks.playerChangedLevel(player);
			}
		});
		bus.addListener((RegisterCommandsEvent event) -> WorldOmensCommand.register(event.getDispatcher()));
	}
}
