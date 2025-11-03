package lotto.view;

import lotto.Error.Error;
import lotto.util.RetryExecutor;
import lotto.validator.InputValidator;

import java.util.List;

public class InputManager {

    public int validateBonus() {
        return RetryExecutor.run(() -> InputValidator.of(Input.readBonus())
                                                .checkEmpty()
                                                .checkNumeric(lotto.Error.Error.INVALID_BONUS_NUMERIC.getMessage())
                                                .asInt());
    }

    public List<Integer> validateWinNumbers() {
        return RetryExecutor.run(() -> InputValidator.of(Input.readWinNumbers())
                                                .checkEmpty()
                                                .checkNumeric()
                                                .asListInt());
    }

    public int validateAmount() {
        return RetryExecutor.run(() -> InputValidator.of(Input.readAmount())
                                                .checkEmpty()
                                                .checkNumeric(Error.INVALID_AMOUNT_NUMERIC.getMessage())
                                                .asInt());
    }
}
