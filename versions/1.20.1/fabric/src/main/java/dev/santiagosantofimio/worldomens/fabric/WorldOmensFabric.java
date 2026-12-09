package dev.santiagosantofimio.worldomens.fabric;

import dev.santiagosantofimio.worldomens.WorldOmensMod;
import dev.santiagosantofimio.worldomens.command.WorldOmensCommand;
import dev.santiagosantofimio.worldomens.platform.Hooks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.world.InteractionResultHolder;

public class WorldOmensFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		WorldOmensMod.init();

		ServerTickEvents.END_SERVER_TICK.register(Hooks::endServerTick);
		ServerTickEvents.END_WORLD_TICK.register(Hooks::endLevelTick);
		ServerLifecycleEvents.SERVER_STOPPED.register(Hooks::serverStopped);
		ServerEntityEvents.ENTITY_LOAD.register(Hooks::entityLoad);
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(Hooks::allowDamage);
		ServerLivingEntityEvents.AFTER_DEATH.register(Hooks::afterDeath);
		UseItemCallback.EVENT.register((player, world, hand) ->
				new InteractionResultHolder<>(Hooks.useItem(player, world, hand), player.getItemInHand(hand)));
		UseBlockCallback.EVENT.register(Hooks::useBlock);
		UseEntityCallback.EVENT.register(Hooks::useEntity);
		PlayerBlockBreakEvents.BEFORE.register(Hooks::beforeBlockBreak);
		EntitySleepEvents.ALLOW_SLEEPING.register(Hooks::allowSleeping);
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> Hooks.playerJoin(handler.player));
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			Hooks.playerLeave(handler.player);
			FabricPlatform.forgetLanguage(handler.player);
		});
		ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) ->
				Hooks.playerChangedLevel(player));
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				WorldOmensCommand.register(dispatcher));
	}
}
