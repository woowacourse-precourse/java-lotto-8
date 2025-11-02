package lotto.domain;


import static lotto.common.LottoConstants.LOTTO_NUMBER_MAX;
import static lotto.common.LottoConstants.LOTTO_NUMBER_MIN;

import java.util.List;
import lotto.error.ErrorMessage;
public class BonusNumber {
    private final int number;

    public BonusNumber(int number, List<Integer> winningNumbers) {
        validate(number, winningNumbers);
        this.number = number;
    }

    private void validate(int number, List<Integer> winningNumbers) {
        validateRange(number);
        validateDuplication(number, winningNumbers);
    }

    private void validateRange(int number) {
        if (isOutOfRange(number)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_RANGE.message());
        }
    }

    private boolean isOutOfRange(int number) {
        return number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX;
    }

    private void validateDuplication(int number, List<Integer> winningNumbers) {
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_DUPLICATE.message());
        }
    }

    public boolean isIn(List<Integer> lottoNumbers) {
        return lottoNumbers.contains(number);
    }
}