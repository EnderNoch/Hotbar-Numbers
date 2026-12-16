package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.hotbarnumbers.Config;
import pl.endernoch.hotbarnumbers.HotbarNumbers;

/**
 * Every inventory screen: since 26.4 each slot is a SlotWidget that draws itself. Hotbar slots are the player's
 * inventory slots 0-8. Before the item = behind it.
 */
@Mixin(SlotWidget.class)
abstract class SlotWidgetMixin {
	@Inject(method = "extractWidgetRenderState", at = @At("HEAD"))
	private void hotbarNumbers$drawBehind(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		if (Config.get().behindItems) {
			draw(graphics, (SlotWidget) (Object) this);
		}
	}

	/** After the item = over it. */
	@Inject(method = "extractWidgetRenderState", at = @At("TAIL"))
	private void hotbarNumbers$drawOver(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		if (!Config.get().behindItems) {
			draw(graphics, (SlotWidget) (Object) this);
		}
	}

	private static void draw(GuiGraphicsExtractor graphics, SlotWidget widget) {
		Slot slot = widget.slot();
		if (!slot.isActive()) {
			return;
		}
		// The creative inventory tab wraps the real slots and numbers them by their place in the menu.
		Slot real = slot instanceof SlotWrapperAccessor wrapper ? wrapper.hotbarNumbers$target() : slot;
		if (real.container instanceof Inventory && Inventory.isHotbarSlot(real.getContainerSlot())) {
			// The widget has a 1 px border; the item sits inside it, as in SlotWidget.
			HotbarNumbers.draw(graphics, real.getContainerSlot(), widget.getX() + 1, widget.getY() + 1);
		}
	}
}
