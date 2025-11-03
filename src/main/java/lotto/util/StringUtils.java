package lotto.util;

import static lotto.constant.ErrorMessage.UTILITY_CLASS_INSTANTIATION_ERROR;

public final class StringUtils {

    private StringUtils() {
        throw new AssertionError(UTILITY_CLASS_INSTANTIATION_ERROR.getMessage());
    }

    public static boolean isBlank(String str) {
        return (str == null || str.isBlank());
    }
}
