package com.rafayshhh.brightness.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.glfw.GLFW;

/**
 * Main client entrypoint for Shhh Brightness Toggle (Minecraft 1.14.4).
 * Option B: Pure lightmap night-vision scaling via LightTextureMixin.
 * Includes safe diagnostics to detect silent mixin failures without per-frame overhead.
 */
public class ShhhBrightnessToggleClient implements ClientModInitializer {
	public static final String MOD_ID = "shhh-brightness-toggle";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
	public static final String CATEGORY = "key.category.shhh-brightness-toggle.main";

	// Keybind 1: Toggle Fullbright ON/OFF (Default: B)
	public static final KeyMapping TOGGLE_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.shhh-brightness-toggle.toggle",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_B,
			CATEGORY
		)
	);

	// Keybind 2: Increase Brightness Level (Default: Up Arrow)
	public static final KeyMapping INCREASE_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.shhh-brightness-toggle.increase",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_UP,
			CATEGORY
		)
	);

	// Keybind 3: Decrease Brightness Level (Default: Down Arrow)
	public static final KeyMapping DECREASE_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.shhh-brightness-toggle.decrease",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_DOWN,
			CATEGORY
		)
	);

	// Diagnostic state: flag set by LightTextureMixin when its wrapped call runs
	public static volatile boolean isMixinActive = false;
	private static boolean hasWarned = false;
	private static int diagnosticTicks = 0;

	/**
	 * Vanilla gamma preservation hooks.
	 * In Option B (pure LightTexture mixin), options.gamma and options.txt are never modified,
	 * ensuring 100% safety on world exit, disconnect, and client termination.
	 */
	public static void saveVanillaGamma() {
		// Option B does not modify options.gamma or options.txt
	}

	public static void restoreVanillaGamma() {
		// Option B does not modify options.gamma or options.txt
	}

	/**
	 * Resets diagnostic tracking so checks begin anew upon toggle or world transition.
	 */
	public static void resetDiagnostic() {
		isMixinActive = false;
		hasWarned = false;
		diagnosticTicks = 0;
	}

	@Override
	public void onInitializeClient() {
		// 1. Initialize configuration from disk
		ShhhBrightnessConfig.load();

		LOGGER.info("[Shhh Brightness Toggle] Initialized for Minecraft 1.14.4 (Lightmap Night-Vision Scaling).");

		// 2. Lifecycle hooks for state consistency and diagnostic reset
		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
			saveVanillaGamma();
			resetDiagnostic();
		});

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			restoreVanillaGamma();
			resetDiagnostic();
		});

		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
			restoreVanillaGamma();
		});

		// 3. Client tick listener for keybind handling and diagnostic check
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null) {
				return;
			}

			// Handle Toggle Key (B)
			while (TOGGLE_KEY.consumeClick()) {
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				config.enabled = !config.enabled;
				ShhhBrightnessConfig.save();
				resetDiagnostic();

				if (config.enabled) {
					int percent = Math.round(config.level * 100.0f);
					sendFeedback(
						client,
						new TranslatableComponent("shhh-brightness-toggle.message.on", percent),
						getLevelColor(config.level)
					);
				} else {
					sendFeedback(
						client,
						new TranslatableComponent("shhh-brightness-toggle.message.off"),
						ChatFormatting.GRAY // Soft neutral gray for OFF state
					);
				}
			}

			// Handle Increase Key (Up Arrow)
			while (INCREASE_KEY.consumeClick()) {
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				if (!config.enabled) {
					config.enabled = true;
					resetDiagnostic();
				}
				float next = Math.min(1.0f, (float) Math.round((config.level + 0.1f) * 10.0f) / 10.0f);
				config.level = next;
				ShhhBrightnessConfig.save();

				int percent = Math.round(next * 100.0f);
				sendFeedback(
					client,
					new TranslatableComponent("shhh-brightness-toggle.message.level", percent),
					getLevelColor(next)
				);
			}

			// Handle Decrease Key (Down Arrow)
			while (DECREASE_KEY.consumeClick()) {
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				if (!config.enabled) {
					config.enabled = true;
					resetDiagnostic();
				}
				float next = Math.max(0.1f, (float) Math.round((config.level - 0.1f) * 10.0f) / 10.0f);
				config.level = next;
				ShhhBrightnessConfig.save();

				int percent = Math.round(next * 100.0f);
				sendFeedback(
					client,
					new TranslatableComponent("shhh-brightness-toggle.message.level", percent),
					getLevelColor(next)
				);
			}

			// Safe diagnostic: if enabled but hook has not run after ~5 seconds (100 ticks) of active gameplay, warn once
			if (ShhhBrightnessConfig.get().enabled && !isMixinActive && !client.isPaused()) {
				diagnosticTicks++;
				if (diagnosticTicks >= 100 && !hasWarned) {
					hasWarned = true;
					LOGGER.warn("Shhh Brightness Toggle: the lightmap hook did not run. Another mod (for example a lighting mod) may be replacing it.");
					client.player.displayClientMessage(
						new TextComponent("Shhh Brightness Toggle: the lightmap hook did not run. Another mod (for example a lighting mod) may be replacing it.")
							.withStyle(ChatFormatting.GOLD),
						false
					);
					client.player.displayClientMessage(
						new TextComponent("Shhh Brightness Toggle: the lightmap hook did not run. Another mod may be replacing it.")
							.withStyle(ChatFormatting.RED),
						true
					);
				}
			}
		});
	}

	public static boolean isBrightnessOn() {
		return ShhhBrightnessConfig.get().enabled;
	}

	public static float getBrightnessLevel() {
		return ShhhBrightnessConfig.get().level;
	}

	// Minecraft 1.14 supports named formatting colors instead of RGB text.
	public static ChatFormatting getLevelColor(float level) {
		if (level <= 0.3f) return ChatFormatting.RED;
		if (level <= 0.5f) return ChatFormatting.GOLD;
		if (level <= 0.7f) return ChatFormatting.YELLOW;
		return ChatFormatting.GREEN;
	}

	/**
	 * Sends an on-screen overlay message with optional dynamic color styling.
	 */
	private static void sendFeedback(Minecraft client, Component message, ChatFormatting color) {
		if (client.player == null) {
			return;
		}

		if (ShhhBrightnessConfig.get().coloredText) {
			// The 1.14 overlay flattens components to plain text.
			message = new TextComponent(message.withStyle(color).getColoredString());
		}

		client.player.displayClientMessage(message, true);
	}
}
