package lotto.view.exception;

import lotto.view.message.InputError;

public class DuplicateLottoInputNumberException extends InputException {
    public DuplicateLottoInputNumberException() {
        super(InputError.INPUT_IS_DUPLICATE_NUMBER_ERROR_MESSAGE);
    }
}
