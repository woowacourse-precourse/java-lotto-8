package lotto.model;

import lotto.common.exception.ErrorMessage;

public class WinLotto {

    private static final int MIN = 1;
    private static final int MAX = 45;

    private final Lotto winLotto;
    private final int bonusNumber;

    public WinLotto(Lotto winLotto, int bonusNumber) {
        validate(winLotto, bonusNumber);
        this.winLotto = winLotto;
        this.bonusNumber = bonusNumber;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public Lotto getWinLotto() {
        return winLotto;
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
        return winLotto.getNumbers().contains(bonusNumber);
    }
}

