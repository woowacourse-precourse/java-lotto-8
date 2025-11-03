package lotto.domain;

import lotto.util.ErrorMessage;
import lotto.util.Validator;

public class BonusNumber {
    private final Integer number;

    public BonusNumber(Integer number) {
        validate(number);
        this.number = number;
    }

    private void validate(Integer number) {
        Validator.validateNumberRange(
            number,
            LottoConfig.MIN_LOTTO_NUMBER,
            LottoConfig.MAX_LOTTO_NUMBER,
            ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE
                    .getMessage(LottoConfig.MIN_LOTTO_NUMBER, LottoConfig.MAX_LOTTO_NUMBER)
        );
    }

    public Integer getNumber() {
        return this.number;
    }
}
