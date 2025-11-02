package lotto.lotto.exception;

import lotto.lotto.message.LottoError;

public class DuplicateLottoNumberException extends LottoException {
    public DuplicateLottoNumberException() {
      super(LottoError.LOTTO_DUPLICATE_ERROR_MESSAGE);
    }
}
