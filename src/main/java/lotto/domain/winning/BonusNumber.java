package lotto.domain.winning;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

public class BonusNumber {
    private static final String WHITE_SPACE = " ";
    private static final Integer LOTTO_MIN = 1;
    private static final Integer LOTTO_MAX = 45;

    private final int number;

    public BonusNumber(String value) {
        validateNotBlank(value);
        validateNotContainsWhiteSpace(value);
        int number = convertToInt(value);
        validateNumberRange(number);
        this.number = number;
    }

    private void validateNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new LottoException(ExceptionMessage.BONUS_NUMBER_REQUIRED);
        }
    }

    private void validateNotContainsWhiteSpace(String value) {
        if (value.contains(WHITE_SPACE)) {
            throw new LottoException(ExceptionMessage.BONUS_NUMBER_CONTAINS_WHITE_SPACE);
        }
    }

    private int convertToInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new LottoException(ExceptionMessage.BONUS_NUMBER_IS_NOT_VALID);
        }
    }

    private void validateNumberRange(int number) {
        if (number < LOTTO_MIN || number > LOTTO_MAX) {
            throw new LottoException(ExceptionMessage.BONUS_NUMBER_RANGE_EXCEEDED);
        }
    }

    public int getNumber() {
        return number;
    }
}
