package lotto.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumbersParser {
    private static final String DELIMITER = ",";

    private WinningNumbersParser() {
    }

    public static List<Integer> parse(String input) {
        String[] numberStrings = input.split(DELIMITER);
        return Arrays.stream(numberStrings)
                .map(String::trim)
                .map(WinningNumbersParser::parseToInteger)
                .collect(Collectors.toList());
    }

    private static Integer parseToInteger(String numberString) {
        try {
            return Integer.parseInt(numberString.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }
}

