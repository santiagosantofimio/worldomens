package dev.santiagosantofimio.worldomens.fabric.mixin;

import dev.santiagosantofimio.worldomens.platform.Hooks;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Unique
	private float worldomens$healthBefore;

	@Inject(method = "hurt", at = @At("HEAD"))
	private void worldomens$beforeDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
		LivingEntity entity = (LivingEntity) (Object) this;
		worldomens$healthBefore = entity.getHealth() + entity.getAbsorptionAmount();
	}

	@Inject(method = "hurt", at = @At("RETURN"))
	private void worldomens$afterDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
		LivingEntity entity = (LivingEntity) (Object) this;
		if (!entity.level().isClientSide() && cir.getReturnValueZ()) {
			float taken = Math.max(0.0f, worldomens$healthBefore - entity.getHealth() - entity.getAbsorptionAmount());
			Hooks.afterDamage(entity, source, amount, taken, false);
		}
	}
}
