package com.rafayshhh.brightness.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Mixin into LightTexture.updateLightTexture to scale the lightmap night-vision factor
 * cleanly without potion icons, particle effects, or modifying game options.
 */
@Mixin(LightTexture.class)
public class LightTextureMixin {

	@WrapOperation(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z"
		),
		require = 0
	)
	private boolean shhh_fakeNightVisionEffect(LocalPlayer player, Holder<MobEffect> effect, Operation<Boolean> original) {
		return (effect.equals(MobEffects.NIGHT_VISION) && ShhhBrightnessConfig.get().enabled)
			|| original.call(player, effect);
	}

	@WrapOperation(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F"
		),
		require = 0
	)
	private float shhh_modifyNightVisionScale(LivingEntity entity, float partialTicks, Operation<Float> original) {
		// Vanilla assumes a real effect instance, even when only the lightmap check was overridden.
		float vanillaValue = entity.hasEffect(MobEffects.NIGHT_VISION) ? original.call(entity, partialTicks) : 0.0f;
		ShhhBrightnessToggleClient.isMixinActive = true;
		if (!ShhhBrightnessConfig.get().enabled) {
			return vanillaValue;
		}
		return Math.max(vanillaValue, ShhhBrightnessToggleClient.getBrightnessLevel());
	}
}
