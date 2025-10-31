package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_BONUS_NUMBER;

public class WinningLotto {

    private final Lotto lotto;
    private final BonusNumber bonusNumber;

    private WinningLotto(Lotto lotto, BonusNumber bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(Lotto lotto, BonusNumber bonusNumber) {
        validateDuplicate(lotto, bonusNumber);
        return new WinningLotto(lotto, bonusNumber);
    }

    private static void validateDuplicate(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.contain(bonusNumber.getValue())) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }
}
