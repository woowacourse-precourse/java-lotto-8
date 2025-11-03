package lotto.domain;

import java.util.List;
import lotto.util.ErrorMessage;
import lotto.util.Validator;

public class BonusNumber {
    private final static int MIN_LOTTO_NUMBER = 1;
    private final static int MAX_LOTTO_NUMBER = 45;
    private final Integer number;

    public BonusNumber(Integer number) {
        validate(number);
        this.number = number;
    }

    private void validate(Integer number) {
        Validator.validateNumberRange(
            number,
            MIN_LOTTO_NUMBER,
            MAX_LOTTO_NUMBER,
                ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE.getMessage(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER)
        );
    }

    public Integer getNumber() {
        return this.number;
    }
}
