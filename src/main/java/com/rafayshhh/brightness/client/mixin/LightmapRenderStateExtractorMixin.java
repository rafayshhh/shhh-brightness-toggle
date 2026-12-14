package com.rafayshhh.brightness.client.mixin;

import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin injecting into Minecraft's LightmapRenderStateExtractor.
 * Applies brightness ambient illumination to the lightmap state without applying
 * any potion effects or status particles to the player on NeoForge 26.1.2.
 */
@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
    @Inject(method = "extract", at = @At("TAIL"), require = 0)
    private void onExtract(LightmapRenderState state, float delta, CallbackInfo ci) {
        if (ShhhBrightnessToggleClient.isBrightnessOn()) {
            float level = ShhhBrightnessToggleClient.getBrightnessLevel();
            state.nightVisionEffectIntensity = Math.max(state.nightVisionEffectIntensity, level);
            state.nightVisionColor = LightmapRenderStateExtractor.WHITE;
            state.needsUpdate = true;
        }
    }
}
