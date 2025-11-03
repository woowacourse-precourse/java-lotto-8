package lotto.validator;

import java.util.List;
import java.util.Objects;
import lotto.enums.LottoGameConstants;
import lotto.enums.ErrorMessage;
import lotto.exception.LottoGameException;

public final class LottoValidator extends Validator<List<Integer>> {
    private static final LottoValidator INSTANCE = new LottoValidator();

    private LottoValidator() {
    }

    public static LottoValidator getInstance() {
        return INSTANCE;
    }

    @Override
    protected ErrorMessage getNullErrorMessage() {
        return ErrorMessage.LOTTO_IS_NULL;
    }

    @Override
    protected void performValidation(final List<Integer> numberList) {
        validateNotEmpty(numberList);
        validateNoNullElement(numberList);
        validateSize(numberList);
        validateNoDuplicates(numberList);
        validateNumberRange(numberList);
    }

    private void validateNotEmpty(final List<Integer> numberList) {
        if (numberList.isEmpty()) {
            throw new LottoGameException(ErrorMessage.LOTTO_IS_EMPTY);
        }
    }

    private void validateNoNullElement(final List<Integer> numberList) {
        boolean hasNull = numberList.stream().anyMatch(Objects::isNull);
        if (hasNull) {
            throw new LottoGameException(ErrorMessage.LOTTO_CONTAINS_NULL);
        }
    }

    private void validateSize(final List<Integer> numberList) {
        if (numberList.size() != LottoGameConstants.LOTTO_NUMBER_SIZE) {
            throw new LottoGameException(ErrorMessage.INVALID_LOTTO_COUNT);
        }
    }

    private void validateNoDuplicates(final List<Integer> numberList) {
        long distinctCount = numberList.stream()
                .distinct()
                .count();
        if (distinctCount != numberList.size()) {
            throw new LottoGameException(ErrorMessage.LOTTO_HAS_DUPLICATES);
        }
    }

    private void validateNumberRange(final List<Integer> numberList) {
        boolean isInvalidRange = numberList.stream().anyMatch(
                number -> number < LottoGameConstants.LOTTO_MIN_NUMBER || number > LottoGameConstants.LOTTO_MAX_NUMBER);
        if (isInvalidRange) {
            throw new LottoGameException(ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE);
        }
    }
}
