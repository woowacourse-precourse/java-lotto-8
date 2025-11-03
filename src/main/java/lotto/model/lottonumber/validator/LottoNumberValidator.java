package lotto.model.lottonumber.validator;

import lotto.model.BonusNumber;
import lotto.model.LottoFeature;
import lotto.model.exception.ModelErrorMessage;
import lotto.model.lottonumber.Lotto;

import java.util.List;

public final class LottoNumberValidator {
    private LottoNumberValidator() {
    }

    public static void validateNumber(final List<Integer> numbers) {
        validateNumberCount(numbers);
        validateDuplicateNumber(numbers);
        validateNumberRange(numbers);
    }

    public static void validateWinningLotto(final Lotto ticket, final BonusNumber bonusNumber) {
        if (ticket.contains(bonusNumber.number())) {
            throw new IllegalArgumentException(ModelErrorMessage.BONUS_NUMBER_DUPLICATED.getMessage());
        }
    }

    private static void validateNumberCount(final List<Integer> numbers) {
        if (numbers.size() != LottoFeature.NUMBER_COUNT) {
            throw new IllegalArgumentException(ModelErrorMessage.NUMBER_COUNT_EXCEEDED.getMessage());
        }
    }

    private static void validateDuplicateNumber(final List<Integer> numbers) {
        if (numbers.stream().distinct().count() != LottoFeature.NUMBER_COUNT) {
            throw new IllegalArgumentException(ModelErrorMessage.NUMBER_DUPLICATED.getMessage());
        }
    }

    private static void validateNumberRange(final List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < LottoFeature.MIN_NUMBER || number > LottoFeature.MAX_NUMBER) {
                throw new IllegalArgumentException(ModelErrorMessage.OUT_OF_LOTTO_NUMBER_RANGE.getMessage());
            }
        }
    }
}
