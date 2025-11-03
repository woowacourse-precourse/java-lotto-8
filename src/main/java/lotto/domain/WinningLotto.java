package lotto.domain;

import java.util.List;

public class WinningLotto {
    Lotto winningLotto;
    BonusNumber bonusNumber;

    private WinningLotto(List<Integer> winningLotto, int bonusNumber) {
        this.winningLotto = new Lotto(winningLotto);
        this.bonusNumber = new BonusNumber(bonusNumber);
    }

    public static WinningLotto from(List<Integer> winningLotto, int bonusNumber) {
        return new WinningLotto(winningLotto, bonusNumber);
    }

    public LottoRank calculateRank(Lotto userTicket) {
        int matchCount = userTicket.countMatched(this.winningLotto);
        boolean hasBonus = userTicket.isInNumbers(this.bonusNumber.getNumber()); // getter 가정
        return LottoRank.valueOf(matchCount, hasBonus);
    }
}
