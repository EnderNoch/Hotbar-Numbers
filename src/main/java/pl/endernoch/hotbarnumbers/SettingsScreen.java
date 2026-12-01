package pl.endernoch.hotbarnumbers;

import com.mojang.serialization.Codec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/** Settings in the look of the game's own options: two sliders, the position button and Done. */
public class SettingsScreen extends OptionsSubScreen {
	public SettingsScreen(Screen parent) {
		super(parent, Minecraft.getInstance().options, Component.translatable("hotbar-numbers.options.title"));
	}

	@Override
	protected void addOptions() {
		Config config = Config.get();
		OptionInstance<Integer> size = new OptionInstance<>(
			"hotbar-numbers.options.size",
			OptionInstance.noTooltip(),
			SettingsScreen::percent,
			new OptionInstance.IntRange(2, 8).xmap(step -> step * 25, percent -> percent / 25, true),
			Codec.intRange(50, 200),
			config.size,
			value -> config.size = value
		);
		OptionInstance<Integer> opacity = new OptionInstance<>(
			"hotbar-numbers.options.opacity",
			OptionInstance.noTooltip(),
			(caption, value) -> value == 0 ? Options.genericValueLabel(caption, CommonComponents.OPTION_OFF) : percent(caption, value),
			new OptionInstance.IntRange(0, 20).xmap(step -> step * 5, percent -> percent / 5, true),
			Codec.intRange(0, 100),
			config.opacity,
			value -> config.opacity = value
		);
		OptionInstance<Boolean> position = OptionInstance.createBoolean(
			"hotbar-numbers.options.position",
			OptionInstance.noTooltip(),
			// Cycle buttons put "Caption: " in front themselves, so only the value is returned here.
			(caption, behind) -> Component.translatable(
				behind ? "hotbar-numbers.options.position.behind" : "hotbar-numbers.options.position.over"),
			config.behindItems,
			value -> config.behindItems = value
		);
		this.list.addSmall(size, opacity);
		this.list.addBig(position);
	}

	private static Component percent(Component caption, int value) {
		return Component.translatable("options.percent_value", caption, value);
	}

	@Override
	public void removed() {
		Config.get().save();
	}
}
