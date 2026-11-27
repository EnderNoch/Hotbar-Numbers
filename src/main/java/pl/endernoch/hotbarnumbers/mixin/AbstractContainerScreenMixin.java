package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.hotbarnumbers.HotbarNumbers;

@Mixin(AbstractContainerScreen.class)
abstract class AbstractContainerScreenMixin {
	/** Każde okno z ekwipunkiem: po narysowaniu slotu paska (sloty 0-8 ekwipunku gracza). */
	@Inject(method = "extractSlot", at = @At("TAIL"))
	private void hotbarNumbers$draw(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
		Slot real = slot instanceof SlotWrapperAccessor wrapper ? wrapper.hotbarNumbers$target() : slot;
		if (real.container instanceof Inventory && Inventory.isHotbarSlot(real.getContainerSlot())) {
			HotbarNumbers.draw(graphics, real.getContainerSlot(), slot.x, slot.y);
		}
	}
}
