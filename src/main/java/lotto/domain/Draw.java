package lotto.domain;

import lotto.global.constant.message.ErrorMessage;

public class Draw {
    private final Lotto winnerlotto;
    public final BonusNumber bonusNumber;

    public Draw(Lotto winnerlotto, BonusNumber bonusNumber) {
        validateDuplicate(winnerlotto, bonusNumber);
        this.winnerlotto = winnerlotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicate(Lotto winnerlotto, BonusNumber bonusNumber) {
        if (winnerlotto.contains(bonusNumber.getBonusNumber())) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_BONUS_NUMBER.getText());
        }
    }

    public Rank correctLotto(Lotto lotto) {
        return Rank.of(matchCountWithWinnerLotto(lotto), isBonusNumberMatched(lotto));
    }

    private boolean isBonusNumberMatched(Lotto lotto) {
        return lotto.contains(bonusNumber.getBonusNumber());
    }

    private int matchCountWithWinnerLotto(Lotto lotto) {
        return (int) lotto.getMatchCount(winnerlotto);
    }
}
