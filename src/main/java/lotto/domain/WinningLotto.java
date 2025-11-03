package lotto.domain;

import java.util.List;

public class WinningLotto {

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }


    public LottoRank match(Lotto lotto) {
        long matchCount = lotto.getNumbers()
                                .stream()
                                .filter(winningLotto.getNumbers()::contains)
                                .count();

        boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);

        return LottoRank.of((int)matchCount, bonusMatch);
    }


    public Lotto getWinningLotto() {
        return winningLotto;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

}
