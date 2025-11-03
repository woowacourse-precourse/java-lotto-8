package lotto.domain.validator;

import java.util.List;
import lotto.domain.Lotto;
import lotto.global.error.ErrorMessages;

public class WinningNumbersValidator {
    public static void validate(List<Integer> numbers, int bonus) {
        LottoValidator.validate(numbers);
        validateNumberRange(bonus);
        validateBonusNoDuplicateNumbers(bonus, numbers);
    }

    private static void validateNumberRange(int bonus) {
        if (bonus < Lotto.MIN_NUMBER || bonus > Lotto.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    ErrorMessages.BONUS_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    private static void validateBonusNoDuplicateNumbers(int bonus, List<Integer> numbers) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(
                    ErrorMessages.BONUS_NUMBER_DUPLICATED.getMessage());
        }
    }
}

