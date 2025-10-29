package lotto.domain.lotto;

import static lotto.domain.lotto.LottoErrorMessage.INVALID_LOTTO_NUMBER_RANGE;

public class LottoBonusNumber {

    private final int bonusNumber;

    public LottoBonusNumber(int bonusNumber) {
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}

