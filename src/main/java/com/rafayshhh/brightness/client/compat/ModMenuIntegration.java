package com.rafayshhh.brightness.client.compat;

import com.rafayshhh.brightness.client.gui.ShhhBrightnessConfigScreen;
import io.github.prospector.modmenu.api.ConfigScreenFactory;
import io.github.prospector.modmenu.api.ModMenuApi;

public class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return ShhhBrightnessConfigScreen::new;
	}
}
