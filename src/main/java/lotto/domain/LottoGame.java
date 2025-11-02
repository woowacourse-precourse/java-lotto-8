package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGame {
    private Lotto winningNumbers;
    private BonusNumber bonusNumber;

    public LottoGame(Lotto winningNumbers, BonusNumber bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public LottoResult calculateResult(List<Lotto> all_lottos) {
        List<Integer> match_count = new ArrayList<>(Collections.nCopies(7,0));
        Integer bonus_match = 0;
        for (Lotto lotto: all_lottos) {
            Integer match = winningNumbers.matchCount(lotto);
            match_count.set(match, match_count.get(match) + 1);
            if (match == 5 && lotto.contains(bonusNumber.value())) {
                bonus_match += 1;
            }
        }
        return new LottoResult(match_count, bonus_match);
    }
}