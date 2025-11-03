package lotto.validation;

import java.util.List;
import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

public class LottoNumbersInputValidator extends AbstractInputValidator {

    private static final String DELIMITER = ",";
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_SIZE = 6;

    public LottoNumbersInputValidator() {
    }

    public void validate(String input) {
        validateNotNull(input, InputError.LOTTO_NULL);
        validateNotBlank(input, InputError.LOTTO_BLANK);
        List<String> tokens = List.of(input.split(DELIMITER));
        validateSizeIsSix(tokens);
        validateAllDigits(tokens);
        List<Integer> numbers = tokens.stream().map(Integer::parseInt).toList();
        validateRange(numbers);
        validateNoDuplicate(numbers);
    }

    void validateSizeIsSix(List<String> tokens) {
        if (tokens.size() != LOTTO_NUMBER_SIZE) {
            throw new InvalidInputException(InputError.LOTTO_SIZE.getMessage());
        }
    }

    private void validateAllDigits(List<String> tokens) {
        if (tokens.stream()
                .anyMatch(token -> token.chars()
                        .anyMatch(ch -> !Character.isDigit(ch)))) {
            throw new InvalidInputException(InputError.LOTTO_NON_DIGIT.getMessage());
        }
    }

    private void validateRange(List<Integer> numbers) {
        if (numbers.stream()
                .anyMatch(n -> n < LOTTO_NUMBER_MIN || n > LOTTO_NUMBER_MAX)) {
            throw new InvalidInputException(InputError.LOTTO_RANGE.getMessage());
        }
    }

    private void validateNoDuplicate(List<Integer> numbers) {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (Integer number : numbers) {
            if (!seen.add(number)) {
                throw new InvalidInputException(InputError.LOTTO_DUPLICATE.getMessage());
            }
        }
    }
}

