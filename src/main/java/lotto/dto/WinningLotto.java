package lotto.dto;

import lotto.domain.Lotto;
import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import static lotto.constants.LottoConstants.LOTTO_MAX_NUMBER;
import static lotto.constants.LottoConstants.LOTTO_MIN_NUMBER;

public record WinningLotto(
    Lotto winningLotto,
    int bonusNumber
) {
    public WinningLotto {
        validateBonusNumber(bonusNumber);
        validateDuplication(winningLotto, bonusNumber);
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < LOTTO_MIN_NUMBER || bonusNumber > LOTTO_MAX_NUMBER) {
            throw LottoException.from(
                    ExceptionMessage.INVALID_LOTTO_NUMBER_RANGE,
                    LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER
            );
        }
    }

    private void validateDuplication(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw LottoException.from(ExceptionMessage.DUPLICATE_LOTTO_NUMBER);
        }
    }
}
