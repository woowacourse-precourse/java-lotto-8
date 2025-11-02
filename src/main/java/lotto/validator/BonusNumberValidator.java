package lotto.validator;

import java.util.List;
import lotto.model.LottoError;

public class BonusNumberValidator {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;

    private BonusNumberValidator() {
    }

    public static int validate(String input, List<Integer> winningNumbers) {
        int bonusNumber = parseBonusNumber(input);
        validateRange(bonusNumber);
        validateNotDuplicate(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private static int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw LottoError.INVALID_BONUS_NUMBER_FORMAT.toException();
        }
    }

    private static void validateRange(int bonusNumber) {
        if (bonusNumber < LOTTO_NUMBER_MIN || bonusNumber > LOTTO_NUMBER_MAX) {
            throw LottoError.INVALID_BONUS_NUMBER_RANGE.toException();
        }
    }

    private static void validateNotDuplicate(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw LottoError.INVALID_BONUS_NUMBER_DUPLICATE.toException();
        }
    }
}