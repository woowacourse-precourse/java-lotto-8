package lotto.model;

import lotto.common.exception.ErrorMessage;

public record WinLotto(Lotto winLotto, int bonusNumber) {

    private static final int MIN = 1;
    private static final int MAX = 45;

    public WinLotto {
        validate(winLotto, bonusNumber);
    }

    private void validate(Lotto winLotto, int bonusNumber) {
        if (isOutOfRange(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_OUT_OF_RANGE.message());
        }
        if (isDuplicatedWithWinLotto(winLotto, bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATED_WITH_WINNING_NUMBER.message());
        }
    }

    private boolean isOutOfRange(int bonusNumber) {
        return bonusNumber < MIN || bonusNumber > MAX;
    }

    private boolean isDuplicatedWithWinLotto(Lotto winLotto, int bonusNumber) {
        return winLotto.numbers().contains(bonusNumber);
    }
}

