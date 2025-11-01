package lotto.util;

import java.util.Arrays;
import java.util.List;

public final class Parser {

    private static final String DELIMITER = ",";

    private Parser() {
    }

    public static int parseStringToInt(String input) {
        return Integer.parseInt(input);
    }

    public static List<Integer> parseStringToList(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
