package frc.robot.util;

import java.util.function.BinaryOperator;

public class Utils {
    private Utils() {}

    public static <T> T operate(T a, T b, BinaryOperator<T> operation) {
        return operation.apply(a, b);
    }

    /**
     * Clamps a value (ensures that a number is within a high and low)
     * @param <T> The type to operate on, must be a number or class extending number
     * @param value value to clamp
     * @param high high value
     * @param low low value
     * @return clamped value
     */
    public static <T extends Number> T clamp(T value, T high, T low) {
        double valueD = value.doubleValue();
        double highD  = high.doubleValue();
        double lowD   = low.doubleValue();
        return (valueD > highD || valueD < lowD) ? (valueD > highD) ? high : low : value;
    }
}
