package com.rafayshhh.brightness.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Mixin into LightTexture.updateLightTexture to scale the lightmap night-vision factor
 * cleanly without potion icons, particle effects, or modifying game options.
 */
@Mixin(LightTexture.class)
public class LightTextureMixin {

	@ModifyExpressionValue(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			ordinal = 0, // Night vision only. Leave the conduit power check unchanged.
			target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z"
		),
		require = 1
	)
	private boolean shhh_fakeNightVisionEffect(boolean original) {
		if (ShhhBrightnessConfig.get().enabled) {
			return true;
		}
		return original;
	}

	@WrapOperation(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F"
		),
		require = 1
	)
	private float shhh_modifyNightVisionScale(LivingEntity entity, float partialTicks, Operation<Float> original) {
		// Vanilla reads the effect duration, so only call it for real night vision.
		float vanillaValue = entity.hasEffect(MobEffects.NIGHT_VISION)
			? original.call(entity, partialTicks) : 0.0f;
		ShhhBrightnessToggleClient.isMixinActive = true;
		if (!ShhhBrightnessConfig.get().enabled) {
			return vanillaValue;
		}
		return Math.max(vanillaValue, ShhhBrightnessToggleClient.getBrightnessLevel());
	}
}
