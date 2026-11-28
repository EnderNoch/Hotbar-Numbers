package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.hotbarnumbers.Config;
import pl.endernoch.hotbarnumbers.HotbarNumbers;

@Mixin(AbstractContainerScreen.class)
abstract class AbstractContainerScreenMixin {
	/** Every inventory screen: hotbar slots are the player's inventory slots 0-8. Before the item = behind it. */
	@Inject(method = "extractSlot", at = @At("HEAD"))
	private void hotbarNumbers$drawBehind(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
		if (Config.get().behindItems) {
			draw(graphics, slot);
		}
	}

	/** After the item = over it. */
	@Inject(method = "extractSlot", at = @At("TAIL"))
	private void hotbarNumbers$drawOver(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
		if (!Config.get().behindItems) {
			draw(graphics, slot);
		}
	}

	private static void draw(GuiGraphicsExtractor graphics, Slot slot) {
		// The creative inventory tab wraps the real slots and numbers them by their place in the menu.
		Slot real = slot instanceof SlotWrapperAccessor wrapper ? wrapper.hotbarNumbers$target() : slot;
		if (real.container instanceof Inventory && Inventory.isHotbarSlot(real.getContainerSlot())) {
			HotbarNumbers.draw(graphics, real.getContainerSlot(), slot.x, slot.y);
		}
	}
}
