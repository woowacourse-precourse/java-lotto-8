package lotto.view.exception;

import lotto.view.message.InputError;

public class InvalidLottotInputNumberSizeException extends InputException {
    public InvalidLottotInputNumberSizeException() {
        super(InputError.INPUT_NOT_CORRECT_SIZE_ERROR_MESSAGE);
    }
}
