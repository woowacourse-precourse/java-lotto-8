package parser;

import java.util.List;
import java.util.Arrays;

public class LottoParser {
    private static final String DELIMITER = ",";

    private LottoParser() {}

    public static List<Integer> parseWinningNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    public static int parseBounsNumber(String input) {
        return Integer.parseInt(input.trim());
    }
}
