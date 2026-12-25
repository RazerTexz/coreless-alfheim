package dev.redstudio.redcore.math;

import lombok.experimental.UtilityClass;

@UtilityClass
public final class ClampUtil {
    public static int clamp(final int input, final int min, final int max) {
        return input < min ? min : input > max ? max : input;
    }
}
