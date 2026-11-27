package pl.endernoch.hotbarnumbers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.ARGB;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Draws a hotbar slot's number in its top left corner, after the item, so over it. */
public final class HotbarNumbers {
	public static final Logger LOGGER = LoggerFactory.getLogger("hotbar-numbers");
	/** Light grey like §7, with a shadow like the item count: readable on any item. */
	private static final int COLOR = 0xAAAAAA;

	private HotbarNumbers() {
	}

	/** {@code x}, {@code y}: top left corner of the item (16×16) in slot {@code slot} (0-8). */
	public static void draw(GuiGraphicsExtractor graphics, int slot, int x, int y) {
		Config config = Config.get();
		if (config.opacity <= 0) {
			return;
		}
		int color = ARGB.color(Math.round(config.opacity * 2.55F), COLOR);
		float scale = config.size / 100.0F;
		graphics.pose().pushMatrix();
		graphics.pose().translate(x + 1, y + 1);
		graphics.pose().scale(scale, scale);
		graphics.text(Minecraft.getInstance().font, String.valueOf(slot + 1), 0, 0, color, true);
		graphics.pose().popMatrix();
	}
}
