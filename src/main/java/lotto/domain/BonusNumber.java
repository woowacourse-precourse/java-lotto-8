package lotto.domain;

import static lotto.domain.LottoConstants.LOTTO_LAST_NUMBER;
import static lotto.domain.LottoConstants.LOTTO_START_NUMBER;
import static lotto.validation.ErrorMessage.BONUS_NUMBER_DUPLICATED_ERROR;
import static lotto.validation.Validation.validateNumberInRange;

public class BonusNumber {
    private final int number;

    private BonusNumber(int number) {
        this.number = number;
    }

    public static BonusNumber of(int number, Lotto lotto) {
        validate(number, lotto);
        return new BonusNumber(number);
    }

    private static void validate(int number, Lotto lotto) {
        validateNumberInRange(number, LOTTO_START_NUMBER, LOTTO_LAST_NUMBER);
        if (lotto.contains(number)) {
            throw new IllegalArgumentException(BONUS_NUMBER_DUPLICATED_ERROR.getMessage());
        }
    }

    public int value() {
        return number;
    }
}