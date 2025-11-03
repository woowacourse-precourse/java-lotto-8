package lotto.validator;

import lotto.enums.ErrorMessage;
import lotto.exception.LottoGameException;

public abstract class Validator<T> {

    public final void validate(T target) {
        validateNotNull(target);
        performValidation(target);
    }

    protected abstract void performValidation(T target);

    private void validateNotNull(T target) {
        if (target == null) {
            throw new LottoGameException(getNullErrorMessage());
        }
    }

    protected abstract ErrorMessage getNullErrorMessage();
}
