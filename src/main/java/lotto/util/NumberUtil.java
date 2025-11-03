package lotto.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Pattern;

public class NumberUtil {
    public static boolean isNumerical(String input) {
        return Pattern.matches("^[1-9]\\d*$", input);
    }

    public static BigDecimal roundToOneDecimal(BigDecimal value) {
        return value.setScale(1, RoundingMode.HALF_UP);
    }
}
