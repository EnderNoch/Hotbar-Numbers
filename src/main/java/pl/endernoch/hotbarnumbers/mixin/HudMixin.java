package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.hotbarnumbers.HotbarNumbers;

@Mixin(Hud.class)
abstract class HudMixin {
	/** Pasek na dole ekranu: po przedmiotach, te same pozycje co w Hud.extractItemHotbar. */
	@Inject(method = "extractItemHotbar", at = @At("TAIL"))
	private void hotbarNumbers$draw(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
		int screenCenter = graphics.guiWidth() / 2;
		int y = graphics.guiHeight() - 16 - 3;
		for (int i = 0; i < 9; i++) {
			HotbarNumbers.draw(graphics, i, screenCenter - 90 + i * 20 + 2, y);
		}
	}
}
