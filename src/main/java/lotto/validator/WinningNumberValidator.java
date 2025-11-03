package lotto.validator;

import java.util.Arrays;
import java.util.List;
import lotto.model.LottoError;

public class WinningNumberValidator {
    private static final String DELIMITER = ",";

    private WinningNumberValidator() {
    }

    public static List<Integer> validate(String input) {
        List<Integer> numbers = parseNumbers(input);
        LottoNumberValidator.validate(numbers);
        return numbers;
    }

    private static List<Integer> parseNumbers(String input) {
        try {
            return Arrays.stream(input.split(DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw LottoError.INVALID_WINNING_NUMBER_FORMAT.toException();
        }
    }
}