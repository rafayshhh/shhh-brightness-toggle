package com.rafayshhh.brightness.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import com.rafayshhh.brightness.client.gui.ShhhBrightnessConfigScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShhhBrightnessToggleClient {
    public static final String MOD_ID = "shhh_brightness_toggle";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
        Identifier.fromNamespaceAndPath("shhh-brightness-toggle", "main")
    );

    public static final KeyMapping TOGGLE_KEY = new KeyMapping(
        "key.shhh-brightness-toggle.toggle",
        InputConstants.KEY_B,
        CATEGORY
    );

    public static final KeyMapping INCREASE_KEY = new KeyMapping(
        "key.shhh-brightness-toggle.increase",
        InputConstants.KEY_UP,
        CATEGORY
    );

    public static final KeyMapping DECREASE_KEY = new KeyMapping(
        "key.shhh-brightness-toggle.decrease",
        InputConstants.KEY_DOWN,
        CATEGORY
    );

    private static double savedGamma = 1.0;
    private static boolean hasSavedGamma = false;

    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(TOGGLE_KEY);
        event.register(INCREASE_KEY);
        event.register(DECREASE_KEY);
    }

    @SubscribeEvent
    public static void onLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        Minecraft client = Minecraft.getInstance();
        if (ShhhBrightnessConfig.get().enabled) {
            saveVanillaGamma(client);
            applyState();
        }
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        restoreVanillaGamma(Minecraft.getInstance());
    }

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("shhh")
                .executes(ctx -> {
                    Minecraft mc = Minecraft.getInstance();
                    mc.execute(() -> mc.setScreenAndShow(new ShhhBrightnessConfigScreen(null)));
                    return 1;
                })
                .then(Commands.literal("toggle")
                    .executes(ctx -> {
                        ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
                        config.enabled = !config.enabled;
                        ShhhBrightnessConfig.save();

                        Minecraft client = Minecraft.getInstance();
                        if (config.enabled) {
                            saveVanillaGamma(client);
                            applyState();
                            int percent = Math.round(config.level * 100.0f);
                            sendFeedback(
                                client,
                                Component.translatable("shhh-brightness-toggle.message.on", percent),
                                getLevelColor(config.level)
                            );
                        } else {
                            restoreVanillaGamma(client);
                            sendFeedback(
                                client,
                                Component.translatable("shhh-brightness-toggle.message.off"),
                                0xAAAAAA
                            );
                        }
                        return 1;
                    })
                )
        );
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.options == null) {
            return;
        }

        while (TOGGLE_KEY.consumeClick()) {
            ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
            config.enabled = !config.enabled;
            ShhhBrightnessConfig.save();

            if (config.enabled) {
                saveVanillaGamma(client);
                applyState();
                int percent = Math.round(config.level * 100.0f);
                sendFeedback(
                    client,
                    Component.translatable("shhh-brightness-toggle.message.on", percent),
                    getLevelColor(config.level)
                );
            } else {
                restoreVanillaGamma(client);
                sendFeedback(
                    client,
                    Component.translatable("shhh-brightness-toggle.message.off"),
                    0xAAAAAA
                );
            }
        }

        while (INCREASE_KEY.consumeClick()) {
            ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
            if (!config.enabled) {
                saveVanillaGamma(client);
                config.enabled = true;
            }
            float next = Math.min(1.0f, (float) Math.round((config.level + 0.1f) * 10.0f) / 10.0f);
            config.level = next;
            ShhhBrightnessConfig.save();

            applyState();
            int percent = Math.round(next * 100.0f);
            sendFeedback(
                client,
                Component.translatable("shhh-brightness-toggle.message.level", percent),
                getLevelColor(next)
            );
        }

        while (DECREASE_KEY.consumeClick()) {
            ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
            if (!config.enabled) {
                saveVanillaGamma(client);
                config.enabled = true;
            }
            float next = Math.max(0.1f, (float) Math.round((config.level - 0.1f) * 10.0f) / 10.0f);
            config.level = next;
            ShhhBrightnessConfig.save();

            applyState();
            int percent = Math.round(next * 100.0f);
            sendFeedback(
                client,
                Component.translatable("shhh-brightness-toggle.message.level", percent),
                getLevelColor(next)
            );
        }

        if (ShhhBrightnessConfig.get().enabled && client.options.gamma().get() < 1.0) {
            client.options.gamma().set(1.0);
        }
    }

    public static synchronized void saveVanillaGamma(Minecraft client) {
        if (!hasSavedGamma && client != null && client.options != null) {
            double current = client.options.gamma().get();
            if (current <= 1.0) {
                savedGamma = current;
                hasSavedGamma = true;
            }
        }
    }

    public static synchronized void restoreVanillaGamma(Minecraft client) {
        if (hasSavedGamma && client != null && client.options != null) {
            client.options.gamma().set(savedGamma);
            hasSavedGamma = false;
        }
    }

    public static void applyState() {
        Minecraft client = Minecraft.getInstance();
        if (client != null && client.options != null && ShhhBrightnessConfig.get().enabled) {
            saveVanillaGamma(client);
            if (client.options.gamma().get() < 1.0) {
                client.options.gamma().set(1.0);
            }
        }
    }

    public static boolean isBrightnessOn() {
        return ShhhBrightnessConfig.get().enabled;
    }

    public static float getBrightnessLevel() {
        return ShhhBrightnessConfig.get().level;
    }

    public static int getLevelColor(float level) {
        float t = Math.clamp((level - 0.1f) / 0.9f, 0.0f, 1.0f);
        int r;
        int g;
        int b;
        if (t < 0.5f) {
            float factor = t / 0.5f;
            r = 255;
            g = Math.round(60.0f + factor * 155.0f);
            b = Math.round(60.0f * (1.0f - factor));
        } else {
            float factor = (t - 0.5f) / 0.5f;
            r = Math.round(255.0f + factor * (85.0f - 255.0f));
            g = Math.round(215.0f + factor * (255.0f - 215.0f));
            b = Math.round(factor * 136.0f);
        }
        return (r << 16) | (g << 8) | b;
    }

    private static void sendFeedback(Minecraft client, MutableComponent message, int rgbColor) {
        if (client.player == null) {
            return;
        }

        if (ShhhBrightnessConfig.get().coloredText) {
            message.withColor(rgbColor);
        }

        client.player.sendOverlayMessage(message);
    }
}
