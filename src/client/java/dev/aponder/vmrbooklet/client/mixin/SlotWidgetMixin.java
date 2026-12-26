package dev.aponder.vmrbooklet.client.mixin;

import dev.aponder.vmrbooklet.client.gui.BookletSlotHighlight;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 26.4 moved slot drawing out of AbstractContainerScreen into one SlotWidget
 * per slot, which draws its item at its own screen position (x + 1, y + 1).
 */
@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {

	// RETURN, not TAIL: the method returns early for inactive and empty slots,
	// which afterSlot skips anyway.
	@Inject(method = "extractWidgetRenderState", at = @At("RETURN"))
	private void vmrbooklet$highlightNeeded(GuiGraphicsExtractor context, CallbackInfo ci) {
		SlotWidget widget = (SlotWidget) (Object) this;
		BookletSlotHighlight.afterSlot(context, widget.slot(), widget.getX() + 1, widget.getY() + 1);
	}
}
