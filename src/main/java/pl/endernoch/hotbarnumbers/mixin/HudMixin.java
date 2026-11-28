package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.hotbarnumbers.Config;
import pl.endernoch.hotbarnumbers.HotbarNumbers;

@Mixin(Hud.class)
abstract class HudMixin {
	/** Over the items: after all of them, same positions as in Hud.extractItemHotbar. */
	@Inject(method = "extractItemHotbar", at = @At("TAIL"))
	private void hotbarNumbers$drawOver(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
		if (Config.get().behindItems) {
			return;
		}
		int screenCenter = graphics.guiWidth() / 2;
		int y = graphics.guiHeight() - 16 - 3;
		for (int i = 0; i < 9; i++) {
			HotbarNumbers.draw(graphics, i, screenCenter - 90 + i * 20 + 2, y);
		}
	}

	/** Behind the items: just before each slot's item. The offhand slot never lands on the 20 px grid. */
	@Inject(method = "extractSlot", at = @At("HEAD"))
	private void hotbarNumbers$drawBehind(GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player,
			ItemStack itemStack, int seed, CallbackInfo ci) {
		if (!Config.get().behindItems || y != graphics.guiHeight() - 16 - 3) {
			return;
		}
		int offset = x - (graphics.guiWidth() / 2 - 90 + 2);
		if (offset >= 0 && offset % 20 == 0 && offset / 20 < 9) {
			HotbarNumbers.draw(graphics, offset / 20, x, y);
		}
	}
}
