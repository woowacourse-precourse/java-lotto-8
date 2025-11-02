package lotto.view.exception;

import lotto.view.message.InputError;

public class NotNumberInputException extends InputException {
    public NotNumberInputException() {
        super(InputError.INPUT_NOT_NUMBER_ERROR_MESSAGE);
    }
}
