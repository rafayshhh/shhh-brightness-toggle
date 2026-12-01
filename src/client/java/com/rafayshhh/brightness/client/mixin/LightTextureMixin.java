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
 * Adapted for Minecraft 1.21.4 (Holder<MobEffect> registry architecture).
 */
@Mixin(LightTexture.class)
public class LightTextureMixin {

	/**
	 * Vanilla LightTexture gates getNightVisionScale behind player.hasEffect(MobEffects.NIGHT_VISION).
	 * If the player does not have a real potion effect, getNightVisionScale is skipped and the night
	 * vision factor defaults to 0.0f.
	 *
	 * When the mod is enabled, we report true so vanilla enters the night-vision branch.
	 */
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

	/**
	 * Wraps GameRenderer.getNightVisionScale to supply our custom brightness level (10% to 100%)
	 * without invoking vanilla getNightVisionScale when the player lacks a real Night Vision effect.
	 */
	@WrapOperation(
		method = "updateLightTexture",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F"
		),
		require = 0
	)
	private float shhh_modifyNightVisionScale(LivingEntity entity, float partialTicks, Operation<Float> original) {
		ShhhBrightnessToggleClient.isMixinActive = true;
		float vanillaValue = 0.0f;
		if (entity.hasEffect(MobEffects.NIGHT_VISION)) {
			vanillaValue = original.call(entity, partialTicks);
		}
		if (!ShhhBrightnessConfig.get().enabled) {
			return vanillaValue;
		}
		return Math.max(vanillaValue, ShhhBrightnessToggleClient.getBrightnessLevel());
	}
}
