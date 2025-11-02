package lotto.view;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.common.LottoConstants;
import lotto.domain.Money;
import lotto.error.ErrorMessage;

public class InputParser {

    public Money parseMoney(String input) {
        int amount = parseInteger(input);
        return new Money(amount);
    }

    public List<Integer> parseWinningNumbers(String input) {
        String[] tokens = input.split(LottoConstants.NUMBER_DELIMITER);
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseInteger)
                .collect(Collectors.toList());
    }

    public int parseBonusNumber(String input) {
        return parseInteger(input);
    }

    private int parseInteger(String input) {
        String validatedInput = validateNotEmpty(input);
        return convertToInt(validatedInput);
    }

    private String validateNotEmpty(String input) {
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_NOT_NUMBER.message());
        }
        return trimmed;
    }

    private int convertToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_NOT_NUMBER.message());
        }
    }
}
