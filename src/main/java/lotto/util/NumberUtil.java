package lotto.util;

import java.util.regex.Pattern;

public class NumberUtil {
    public static boolean isNumerical(String input) {
        return Pattern.matches("^[1-9]\\d*$", input);
    }
}
