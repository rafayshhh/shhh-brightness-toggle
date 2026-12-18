package com.rafayshhh.brightness.client.gui;

import com.rafayshhh.brightness.client.ShhhBrightnessToggleClient;
import com.rafayshhh.brightness.client.config.ShhhBrightnessConfig;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;

/**
 * In-game configuration screen for Shhh Brightness Toggle (Minecraft 1.14.4).
 * Accessible via Mod Menu or custom keybinds.
 */
public class ShhhBrightnessConfigScreen extends Screen {
	private final Screen parent;

	public ShhhBrightnessConfigScreen(Screen parent) {
		super(new TranslatableComponent("shhh-brightness-toggle.config.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int centerX = this.width / 2 - 105;
		int startY = this.height / 4 + 24;

		// 1. Fullbright ON/OFF Toggle Button
		Button toggleButton = new Button(
			centerX, startY, 210, 20,
			getToggleMessage(),
			button -> {
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				config.enabled = !config.enabled;
				ShhhBrightnessConfig.save();
				ShhhBrightnessToggleClient.resetDiagnostic();
				button.setMessage(getToggleMessage());
			}
		);
		this.addButton(toggleButton);

		// 2. Brightness Level Slider (10% to 100%)
		double initialSliderValue = (ShhhBrightnessConfig.get().level - 0.1) / 0.9;
		AbstractSliderButton slider = new AbstractSliderButton(centerX, startY + 28, 210, 20, initialSliderValue) {
			@Override
			protected void updateMessage() {
				float currentLevel = ShhhBrightnessConfig.get().level;
				int percent = Math.round(currentLevel * 100.0f);
				Component text = new TranslatableComponent("shhh-brightness-toggle.config.level", percent);
				if (ShhhBrightnessConfig.get().coloredText) {
					text.withStyle(ShhhBrightnessToggleClient.getLevelColor(currentLevel));
				}
				setMessage(text.getColoredString());
			}

			@Override
			protected void applyValue() {
				float newLevel = (float) Math.round((0.1 + this.value * 0.9) * 10.0) / 10.0f;
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				config.level = Math.max(0.1f, Math.min(1.0f, newLevel));
				ShhhBrightnessConfig.save();
				updateMessage();
			}
		};
		int initialPercent = Math.round(ShhhBrightnessConfig.get().level * 100.0f);
		Component initialSliderText = new TranslatableComponent("shhh-brightness-toggle.config.level", initialPercent);
		if (ShhhBrightnessConfig.get().coloredText) {
			initialSliderText.withStyle(ShhhBrightnessToggleClient.getLevelColor(ShhhBrightnessConfig.get().level));
		}
		slider.setMessage(initialSliderText.getColoredString());
		this.addButton(slider);

		// 3. Colored Messages ON/OFF Toggle Button
		Button colorToggleButton = new Button(
			centerX, startY + 56, 210, 20,
			getColorToggleMessage(),
			button -> {
				ShhhBrightnessConfig config = ShhhBrightnessConfig.get();
				config.coloredText = !config.coloredText;
				ShhhBrightnessConfig.save();
				button.setMessage(getColorToggleMessage());
				int p = Math.round(config.level * 100.0f);
				Component updatedText = new TranslatableComponent("shhh-brightness-toggle.config.level", p);
				if (config.coloredText) {
					updatedText.withStyle(ShhhBrightnessToggleClient.getLevelColor(config.level));
				}
				slider.setMessage(updatedText.getColoredString());
			}
		);
		this.addButton(colorToggleButton);

		// 4. Done Button
		Button doneButton = new Button(
			centerX, startY + 96, 210, 20,
			new TranslatableComponent("gui.done").getString(),
			button -> onClose()
		);
		this.addButton(doneButton);
	}

	@Override
	public void render(int mouseX, int mouseY, float partialTick) {
		this.renderBackground();
		drawCenteredString(this.font, this.title.getString(), this.width / 2, this.height / 4, 0xFFFFFF);
		super.render(mouseX, mouseY, partialTick);
	}

	@Override
	public void onClose() {
		ShhhBrightnessConfig.save();
		if (this.minecraft != null) {
			this.minecraft.setScreen(this.parent);
		}
	}

	private String getToggleMessage() {
		return new TranslatableComponent("shhh-brightness-toggle.config.toggle").getString() + ": "
			+ new TranslatableComponent(ShhhBrightnessConfig.get().enabled ? "options.on" : "options.off").getString();
	}

	private String getColorToggleMessage() {
		return new TranslatableComponent("shhh-brightness-toggle.config.colored_text").getString() + ": "
			+ new TranslatableComponent(ShhhBrightnessConfig.get().coloredText ? "options.on" : "options.off").getString();
	}
}
