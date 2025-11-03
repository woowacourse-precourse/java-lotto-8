package lotto.validator;

import java.util.HashSet;
import java.util.List;

import static lotto.constants.ErrorMessage.*;
import static lotto.constants.LottoConstants.*;

public class LottoNumberValidator {

    public static void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        validateRange(numbers);
    }

    public static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE);
        }
    }

    public static void validateDuplicate(List<Integer> numbers) {
        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw new IllegalArgumentException(DUPLICATE_LOTTO_NUMBER);
        }
    }

    public static void validateRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> !isInRange(number))) {
            throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
        }
    }

    public static void validateBonusRange(int bonusNumber) {
        if (!isInRange(bonusNumber)) {
            throw new IllegalArgumentException(INVALID_BONUS_RANGE);
        }
    }

    private static boolean isInRange(int number) {
        return number >= MIN_LOTTO_NUMBER && number <= MAX_LOTTO_NUMBER;
    }
}