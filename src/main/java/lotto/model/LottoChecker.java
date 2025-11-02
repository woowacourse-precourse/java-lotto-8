package lotto.model;

import lotto.domain.Lotto;
import lotto.dto.LottoMatchInfo;
import lotto.dto.LottoWinningNumber;

public class LottoChecker {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public LottoChecker(LottoWinningNumber winningNumber){
        this(winningNumber.lotto(), winningNumber.bonusNumber());
    }

    public LottoChecker(Lotto winningLotto, int bonusNumber){
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public LottoMatchInfo check(Lotto lotto){
        return lotto.countMatchedNumber(winningLotto, bonusNumber);
    }
}
