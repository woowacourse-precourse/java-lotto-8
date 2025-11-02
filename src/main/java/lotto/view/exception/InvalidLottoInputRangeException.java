package lotto.view.exception;

import lotto.view.message.InputError;

public class InvalidLottoInputRangeException extends InputException {
    public InvalidLottoInputRangeException() {
        super(InputError.INPUT_OUT_OF_RANGE_ERROR_MESSAGE);
    }
}
