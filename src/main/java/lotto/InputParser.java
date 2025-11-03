package lotto;

import java.util.Arrays;

public class InputParser {

    public int parseAmountPaid(String input) {
        validateNotBlank(input);

        int amountPaid = parseNumber(input);
        validatePositive(amountPaid);

        return amountPaid;
    }

    public int[] parseWinningNumbers(String input) {
        validateNotBlank(input);

        String[] tokens = input.split(",");

        return parseNumbers(tokens);
    }

    public int parseBonusNumber(String input) {
        validateNotBlank(input);

        return parseNumber(input);
    }

    private int[] parseNumbers(String[] values) {
        return Arrays.stream(values)
                .mapToInt(this::parseNumber)
                .toArray();
    }

    private void validatePositive(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("[ERROR] 양수가 아닙니다.");
        }
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닙니다.");
        }
    }

    private void validateNotBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] null 또는 빈값입니다.");
        }
    }
}
