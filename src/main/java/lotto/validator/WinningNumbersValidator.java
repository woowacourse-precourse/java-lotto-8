package lotto.validator;

import java.util.List;
import java.util.Objects;
import lotto.enums.LottoGameConstants;
import lotto.enums.ErrorMessage;
import lotto.exception.LottoGameException;

public final class WinningNumbersValidator extends Validator<List<Integer>> {
    private static final WinningNumbersValidator INSTANCE = new WinningNumbersValidator();

    private WinningNumbersValidator() {
    }

    public static WinningNumbersValidator getInstance() {
        return INSTANCE;
    }

    @Override
    protected ErrorMessage getNullErrorMessage() {
        return ErrorMessage.WINNING_NUMBERS_IS_NULL;
    }

    @Override
    protected void performValidation(final List<Integer> winningNumbers) {
        validateNotEmpty(winningNumbers);
        validateNoNullElement(winningNumbers);
        validateSize(winningNumbers);
        validateNoDuplicates(winningNumbers);
        validateNumberRange(winningNumbers);
    }


    private void validateNotEmpty(final List<Integer> winningNumbers) {
        if (winningNumbers.isEmpty()) {
            throw new LottoGameException(ErrorMessage.WINNING_NUMBERS_IS_EMPTY);
        }
    }

    private void validateNoNullElement(final List<Integer> winningNumbers) {
        boolean hasNull = winningNumbers.stream().anyMatch(Objects::isNull);
        if (hasNull) {
            throw new LottoGameException(ErrorMessage.WINNING_NUMBERS_CONTAINS_NULL);
        }
    }

    private void validateSize(final List<Integer> winningNumbers) {
        if (winningNumbers.size() != LottoGameConstants.LOTTO_NUMBER_SIZE) {
            throw new LottoGameException(ErrorMessage.INVALID_WINNING_NUMBERS_COUNT);
        }
    }

    private void validateNoDuplicates(List<Integer> numberList) {
        long distinctCount = numberList.stream()
                .distinct()
                .count();
        if (distinctCount != numberList.size()) {
            throw new LottoGameException(ErrorMessage.WINNING_NUMBERS_HAS_DUPLICATES);
        }
    }


    private void validateNumberRange(final List<Integer> winningNumbers) {
        boolean isInvalidRange = winningNumbers.stream().anyMatch(
                number -> number < LottoGameConstants.LOTTO_MIN_NUMBER || number > LottoGameConstants.LOTTO_MAX_NUMBER);
        if (isInvalidRange) {
            throw new LottoGameException(ErrorMessage.WINNING_NUMBER_OUT_OF_RANGE);
        }
    }
}
