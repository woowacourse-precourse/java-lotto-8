package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_BONUS_NUMBER;

import java.util.Optional;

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

    public Optional<LottoRank> calculateRank(Lotto targetLotto) {
        int match = lotto.countMatchingNumbers(targetLotto);
        boolean hasBonus = targetLotto.contain(bonusNumber.getValue());

        return LottoRank.findBy(match, hasBonus);
    }

    private static void validateDuplicate(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.contain(bonusNumber.getValue())) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }
}
