package dev.aponder.vmrbooklet.client.mixin;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

	// 26.4 replaced the hoveredSlot field with this method.
	@Invoker("getHoveredSlot")
	SlotWidget vmrbooklet$getHoveredSlot();
}
