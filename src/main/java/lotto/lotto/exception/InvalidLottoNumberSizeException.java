package lotto.lotto.exception;

import lotto.lotto.message.LottoError;

public class InvalidLottoNumberSizeException extends LottoException {
    public InvalidLottoNumberSizeException() {
        super(LottoError.LOTTO_SIZE_ERROR_MESSAGE);
    }
}
