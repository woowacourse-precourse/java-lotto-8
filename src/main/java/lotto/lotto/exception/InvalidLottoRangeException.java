package lotto.lotto.exception;

import lotto.lotto.message.LottoError;

public class InvalidLottoRangeException extends LottoException {
    public InvalidLottoRangeException() {
        super(LottoError.LOTTO_RANGE_ERROR_MESSAGE);
    }
}
