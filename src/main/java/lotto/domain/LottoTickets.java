package lotto.domain;

import lotto.Lotto;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class LottoTickets {
    private final List<Lotto> lottos;

    public LottoTickets(List<Lotto> lottos) {
        this.lottos = Collections.unmodifiableList(lottos);
    }

    public int count() {
        return lottos.size();
    }

    public void calculateRankForEachLotto(WinningNumbers winningNumbers, BonusNumber bonusNumber, Map<Rank, Integer> rankCountMap) {
        for (Lotto lotto : lottos) {
            int matchCount = winningNumbers.countMatchWith(lotto);
            boolean hasBonus = bonusNumber.isContainedIn(lotto);
            Rank rank = Rank.determineRank(matchCount, hasBonus);
            rankCountMap.put(rank, rankCountMap.get(rank) + 1);
        }
    }

    public void forEachLotto(LottoProcessor processor) {
        for (Lotto lotto : lottos) {
            processor.process(lotto);
        }
    }

    @FunctionalInterface
    public interface LottoProcessor {
        void process(Lotto lotto);
    }
}

