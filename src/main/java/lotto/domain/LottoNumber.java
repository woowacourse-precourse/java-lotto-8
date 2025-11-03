package lotto.domain;

import static lotto.constant.LottoConstants.LOTTO_NUMBER_MAX;
import static lotto.constant.LottoConstants.LOTTO_NUMBER_MIN;
import static lotto.constant.Message.Error.LottoNumber.OUT_OF_RANGE;

public record LottoNumber(int value) {

    public LottoNumber {
        validateRange(value);
    }

    private void validateRange(int number) {
        if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(OUT_OF_RANGE);
        }
    }
}
