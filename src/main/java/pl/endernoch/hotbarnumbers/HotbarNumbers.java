package pl.endernoch.hotbarnumbers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Rysuje cyfrę slotu paska w lewym górnym rogu, po przedmiocie, czyli nad nim. */
public final class HotbarNumbers {
	/** Jasnoszary jak §7, z cieniem jak liczba przedmiotów: czytelny na każdym przedmiocie. */
	private static final int COLOR = 0xFFAAAAAA;

	private HotbarNumbers() {
	}

	/** {@code x}, {@code y}: lewy górny róg przedmiotu (16×16) w slocie {@code slot} (0-8). */
	public static void draw(GuiGraphicsExtractor graphics, int slot, int x, int y) {
		graphics.text(Minecraft.getInstance().font, String.valueOf(slot + 1), x + 1, y + 1, COLOR, true);
	}
}
