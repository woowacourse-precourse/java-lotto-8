package lotto.util;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    private static final String SPLIT_DELIMITER = ",";

    private InputParser() {
    }

    public static List<Integer> winnerNumberParse(String input) {
        String[] splitData = input.split(SPLIT_DELIMITER);

        return Arrays.stream(splitData)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    public static int ParseNumber(String input) {
        return Integer.parseInt(input.trim());
    }

}
