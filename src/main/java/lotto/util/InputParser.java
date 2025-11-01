package lotto.util;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    private static final String SPLIT_DELIMITER = ",";

    private InputParser() {
    }

    public static List<Integer> winnerNumberParse(String input) {
        return Arrays.stream(input.split(SPLIT_DELIMITER))
                .map(InputParser::parseNumber)
                .toList();
    }

    public static int parseNumber(String input) {
        return Integer.parseInt(input.trim());
    }

}
