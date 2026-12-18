package com.rafayshhh.brightness.client.compat;

import com.rafayshhh.brightness.client.gui.ShhhBrightnessConfigScreen;
import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import net.minecraft.client.gui.screens.Screen;
import java.util.function.Function;
import io.github.prospector.modmenu.api.ModMenuApi;

public class ModMenuIntegration implements ModMenuApi {
	@Override
	public String getModId() {
		return ShhhBrightnessToggleClient.MOD_ID;
	}

	@Override
	public Function<Screen, ? extends Screen> getConfigScreenFactory() {
		return ShhhBrightnessConfigScreen::new;
	}
}
