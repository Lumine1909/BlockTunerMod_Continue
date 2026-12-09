package io.github.lumine1909.blocktuner.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;

public class InputUtil {

    public static final MouseButtonEvent DUMMY_EVENT = new MouseButtonEvent(0, 0, new MouseButtonInfo(0, 0));

    public static boolean hasControlDown() {
        return Minecraft.getInstance().hasControlDown();
    }

    public static boolean hasShiftDown() {
        return Minecraft.getInstance().hasShiftDown();
    }
}
