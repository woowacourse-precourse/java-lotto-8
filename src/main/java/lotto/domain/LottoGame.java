package lotto.domain;

import lotto.config.AppConfig;
import lotto.domain.winningPolicy.WinningPolicy;

import java.util.*;

public class LottoGame {
    private Lotto winningNumbers;
    private BonusNumber bonusNumber;

    public LottoGame(Lotto winningNumbers, BonusNumber bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public LottoResult calculateResult(List<Lotto> all_lottos) {
        Map<Prize, Integer> prizes = new HashMap<Prize, Integer>();
        Integer bonus_match = 0;
        for (Lotto lotto: all_lottos) {
            Prize prize = evaluate(lotto);
            if (prizes.containsKey(prize)) {
                prizes.put(prize, prizes.get(prize) + 1);
                continue;
            }
            prizes.put(prize, 1);
        }
        return new LottoResult(prizes);
    }

    private Prize evaluate(Lotto lotto) {
        return AppConfig.winningPolicies().stream()
                .filter(policy -> policy.matches(lotto, winningNumbers, bonusNumber))
                .map(WinningPolicy::getPrize)
                .findFirst()
                .orElse(Prize.none);
    }
}