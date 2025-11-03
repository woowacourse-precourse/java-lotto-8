package lotto.util;

import java.util.Arrays;
import java.util.List;
import lotto.common.ErrorMessage;

public class Parser {
    public int parseAmount(String amountInput) {
        return parseStringToInt(amountInput, ErrorMessage.INVALID_AMOUNT_NUMBER);
    }

    public int parseBonusNumber(String input) {
        return parseStringToInt(input, ErrorMessage.INVALID_BONUS_NUMBER);
    }

    private int parseStringToInt(String input, ErrorMessage errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
    }

    public List<Integer> parseMainNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER.getMessage());
        }
    }
}
