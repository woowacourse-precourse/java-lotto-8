package lotto.domain;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class WinningLotto {
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int RANDOM_NUMBER_LEN = 7;
    private static final int LOTTO_NUMBER_LEN = 6;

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
