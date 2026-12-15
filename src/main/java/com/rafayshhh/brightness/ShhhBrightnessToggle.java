package com.rafayshhh.brightness;

import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import com.rafayshhh.brightness.client.gui.ShhhBrightnessConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.ConfigScreenHandler;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ShhhBrightnessToggle.MOD_ID)
public class ShhhBrightnessToggle {
    public static final String MOD_ID = "shhh_brightness_toggle";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public ShhhBrightnessToggle(ModContainer container, IEventBus modEventBus) {
        if (FMLEnvironment.dist != Dist.CLIENT) return;
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(ShhhBrightnessToggleClient::onRegisterKeyMappings);
        NeoForge.EVENT_BUS.register(ShhhBrightnessToggleClient.class);

        container.registerExtensionPoint(
            ConfigScreenHandler.ConfigScreenFactory.class,
            () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ShhhBrightnessConfigScreen(parent))
        );
    }

    private void clientSetup(FMLClientSetupEvent event) {
        ShhhBrightnessConfig.load();
        LOGGER.info("[Shhh Brightness Toggle] Initialized for Minecraft 1.20.4 (NeoForge).");
    }
}
