package lotto.view;

import static lotto.global.ValidateMessage.INVALID_EMPTY_INPUT;
import static lotto.global.ValidateMessage.INVALID_FORMAT;
import static lotto.global.ValidateMessage.INVALID_NOT_NUMBER;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class ConsoleInput {

    public int readPurchaseAmount() {
        String input = Console.readLine();
        validateIsNotEmpty(input);
        return parseToInt(input, INVALID_NOT_NUMBER.toString());
    }

    public List<Integer> readWinningNumbers() {
        String input = Console.readLine();
        validateIsNotEmpty(input);

        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(numberStr -> parseToInt(numberStr, INVALID_FORMAT.toString()))
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_FORMAT.toString());
        }
    }

    public int readBonusNumber() {
        String input = Console.readLine();
        validateIsNotEmpty(input);
        return parseToInt(input, INVALID_NOT_NUMBER.toString());
    }

    private void validateIsNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_EMPTY_INPUT.toString());
        }
    }

    private int parseToInt(String input, String errorMessage) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage, e);
        }
    }
}
