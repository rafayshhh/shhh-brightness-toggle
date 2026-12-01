package com.rafayshhh.brightness.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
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

	@ModifyExpressionValue(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z"
		),
		require = 0
	)
	private boolean shhh_fakeNightVisionEffect(boolean original) {
		if (ShhhBrightnessConfig.get().enabled) {
			return true;
		}
		return original;
	}

	@ModifyExpressionValue(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F"
		),
		require = 0
	)
	private float shhh_modifyNightVisionScale(float vanillaValue) {
		ShhhBrightnessToggleClient.isMixinActive = true;
		if (!ShhhBrightnessConfig.get().enabled) {
			return vanillaValue;
		}
		return Math.max(vanillaValue, ShhhBrightnessToggleClient.getBrightnessLevel());
	}
}
