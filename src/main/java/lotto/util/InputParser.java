package lotto.util;

import java.util.Arrays;
import java.util.List;
import lotto.exception.ErrorMessage;

public class InputParser {

    private static final String LOTTO_NUMBER_DELIMITER = ",";

    public int parsePurchaseAmount(String input) {
        validateEmpty(input);
        return parseNumber(input);
    }

    public List<Integer> parseLotto(String input) {
        validateEmpty(input);
        return Arrays.stream(input.split(LOTTO_NUMBER_DELIMITER))
                     .map(String::trim)
                     .map(this::parseNumber)
                     .toList();
    }

    public int parseBonusNumber(String input) {
        validateEmpty(input);
        return parseNumber(input);
    }

    private Integer parseNumber(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    private void validateEmpty(String input) {
        if (input == null || input.isEmpty() || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }
    }
}
