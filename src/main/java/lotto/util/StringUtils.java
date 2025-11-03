package lotto.util;

import java.util.Arrays;
import java.util.List;

public class StringUtils {

    private static final String DEFAULT_SEPARATOR = ",";

    private StringUtils() {
    }

    public static List<String> split(String input) {
        return split(input, DEFAULT_SEPARATOR);
    }

    public static List<String> split(String input, String separator) {
        String[] split = input.split(separator);
        return Arrays.asList(split);
    }
}
