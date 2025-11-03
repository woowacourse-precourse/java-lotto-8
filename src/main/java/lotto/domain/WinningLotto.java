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

    private WinningLotto(Lotto winningLotto, BonusNumber bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto generate() {
        List<Integer> sevenNumbers = Randoms.pickUniqueNumbersInRange(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, RANDOM_NUMBER_LEN);
        List<Integer> sixNumbers = sevenNumbers.subList(0, LOTTO_NUMBER_LEN);
        Lotto lottoNumber = new Lotto(sixNumbers);

        Integer bonus = sevenNumbers.get(LOTTO_NUMBER_LEN);
        BonusNumber bonusNumber = new BonusNumber(bonus);
        return new WinningLotto(lottoNumber, bonusNumber);
    }

    public LottoRank calculateRank(Lotto userTicket) {
        int matchCount = userTicket.countMatched(this.winningLotto);
        boolean hasBonus = userTicket.isInNumbers(this.bonusNumber.getNumber()); // getter 가정
        return LottoRank.valueOf(matchCount, hasBonus);
    }
}
