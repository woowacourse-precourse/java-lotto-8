package lotto.domain.winning;

import lotto.domain.LottoRank;
import lotto.domain.lotto.Lotto;
import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

public class WinningNumbers {
    private final WinningLotto winningLotto;
    private final BonusNumber bonusNumber;

    public WinningNumbers(WinningLotto winningLotto, BonusNumber bonusNumber) {
        validateIsDuplicates(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateIsDuplicates (WinningLotto winningLotto, BonusNumber bonusNumber) {
        if(winningLotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new LottoException(ExceptionMessage.WINNING_NUMBERS_IS_DUPLICATED);
        }
    }

    public LottoRank calculate(Lotto lotto) {
        int matchCount = calculateMatchCount(lotto);
        boolean bonusMatch = calculateBonusMatch(lotto);

        return LottoRank.getRank(matchCount, bonusMatch);
    }

    private int calculateMatchCount(Lotto lotto) {
        return (int) lotto.getNumbers()
                .stream()
                .filter(winningLotto.getNumbers()::contains)
                .count();
    }

    private boolean calculateBonusMatch(Lotto lotto) {
        return lotto.getNumbers().contains(bonusNumber.getNumber());
    }
}
