package io.github.lumine1909.blocktuner.display;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.narration.NarrationTrigger;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface RenderableNonWidget extends Renderable, GuiEventListener, NarratableEntry {

    @Override
    default boolean isFocused() {
        return false;
    }

    @Override
    default void setFocused(boolean focused) {

    }

    @Override
    default NarrationPriority narrationPriority(NarrationTrigger narrationTrigger) {
        return NarrationPriority.NONE;
    }

    @Override
    default void updateNarration(NarrationElementOutput output) {
    }
}
