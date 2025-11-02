package lotto.domain;

import static lotto.domain.LottoConstants.LEAST_PAY_AMOUNT;
import static lotto.validation.Validation.validateMultipleNumber;

public record PayAmount(Integer value) {

    public PayAmount(Integer value) {
        validateMultipleNumber(value, LEAST_PAY_AMOUNT);
        this.value = value;
    }
}
