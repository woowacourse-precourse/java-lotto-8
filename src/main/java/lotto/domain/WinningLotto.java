package lotto.domain;

import java.util.List;
import lotto.util.ErrorMessage;

public class WinningLotto {
    Lotto winningLotto;
    BonusNumber bonusNumber;

    private WinningLotto(Lotto winningLotto, BonusNumber bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto from(Lotto winningLotto, BonusNumber bonusNumber) {
        return new WinningLotto(winningLotto, bonusNumber);
    }

    private void validate(Lotto winningLotto, BonusNumber bonusNumber) {
        if (winningLotto.isInNumbers(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_DUPLICATE.getMessage());
        }
    }

    public LottoRank calculateRank(Lotto userTicket) {
        int matchCount = userTicket.countMatched(this.winningLotto);
        boolean hasBonus = userTicket.isInNumbers(this.bonusNumber.getNumber());
        return LottoRank.valueOf(matchCount, hasBonus);
    }
}