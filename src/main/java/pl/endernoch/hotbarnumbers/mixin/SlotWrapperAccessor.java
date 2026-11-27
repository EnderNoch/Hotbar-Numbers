package pl.endernoch.hotbarnumbers.mixin;

import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Zakładka ekwipunku w trybie kreatywnym owija prawdziwe sloty, a numer slotu ma z listy menu. */
@Mixin(targets = "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$SlotWrapper")
public interface SlotWrapperAccessor {
	@Accessor("target")
	Slot hotbarNumbers$target();
}
