package lotto.validator;

import lotto.enums.ErrorMessage;
import lotto.exception.LottoGameException;

public final class InputStringValidator extends Validator<String> {
    private static final InputStringValidator INSTANCE = new InputStringValidator();
    private static final String DEFAULT_DELIMITER = ",";
    private static final String NOW_ALLOWED_DELIMITERS = ".*[;:|/\\\\].*";
    private static final String STRING = "\".*[a-zA-Z].*\"";
    private static final String CONSECUTIVE_COMMAS = ",,";

    private InputStringValidator() {
    }

    public static InputStringValidator getInstance() {
        return INSTANCE;
    }

    @Override
    protected ErrorMessage getNullErrorMessage() {
        return ErrorMessage.INPUT_NULL;
    }

    @Override
    protected void performValidation(final String input) {
        validateNotEmpty(input);
        validateNotBlank(input);
        validateContainString(input);
        validateDelimiter(input);
        validateCommaFormat(input);
    }

    private void validateNotEmpty(final String input) {
        if (input.isEmpty()) {
            throw new LottoGameException(ErrorMessage.INPUT_EMPTY);
        }
    }

    private void validateNotBlank(final String input) {
        if (input.isBlank()) {
            throw new LottoGameException(ErrorMessage.INPUT_BLANK);
        }
    }

private void validateContainString(final String input) {
    if (input.matches(STRING)) {
        throw new LottoGameException(ErrorMessage.INPUT_ONLY_NUMBERS);
    }
}


    private void validateDelimiter(final String input) {
        if (input.matches(NOW_ALLOWED_DELIMITERS)) {
            throw new LottoGameException(ErrorMessage.INVALID_DELIMITER);
        }
    }

    private void validateCommaFormat(final String input) {
        if (input.contains(CONSECUTIVE_COMMAS)) {
            throw new LottoGameException(ErrorMessage.CONSECUTIVE_COMMAS);
        }
        if (input.startsWith(DEFAULT_DELIMITER)) {
            throw new LottoGameException(ErrorMessage.STARTS_WITH_COMMA);
        }
        if (input.endsWith(DEFAULT_DELIMITER)) {
            throw new LottoGameException(ErrorMessage.ENDS_WITH_COMMA);
        }
    }
}
