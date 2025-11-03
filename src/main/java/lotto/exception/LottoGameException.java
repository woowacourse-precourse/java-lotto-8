package lotto.exception;

import lotto.enums.ErrorMessage;

public class LottoGameException extends IllegalArgumentException {
    
    public LottoGameException(ErrorMessage errorMessage) {
        super(errorMessage.getMessage());
    }
}
