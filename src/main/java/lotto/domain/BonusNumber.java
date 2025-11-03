package lotto.domain;

import lotto.exception.ErrorMessage;
import lotto.util.LottoNumberValidator;
import lotto.util.StringNullValidator;

public class BonusNumber {
    private final int number;

    private BonusNumber(int number) {
        LottoNumberValidator.validateLottoNumberRange(number);
        this.number = number;
    }

    public static BonusNumber from(String input) {
        StringNullValidator.validateNull(input, ErrorMessage.ERROR_BONUS_NOT_NUMBER);
        try {
            int number = Integer.parseInt(input.trim());
            return new BonusNumber(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_BONUS_NOT_NUMBER);
        }
    }

    public int getNumber() {
        return number;
    }
}
