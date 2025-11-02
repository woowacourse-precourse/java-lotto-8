package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class StatisticsCalculator {
    public LottoResult calculate(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> stats = initializeStatisticsMap();

        for (Lotto lotto : userLottos) {
            Rank rank = winningLotto.calculateRank(lotto);
            stats.put(rank, stats.get(rank) + 1);
        }

        return new LottoResult(stats);
    }

    private Map<Rank, Integer> initializeStatisticsMap() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            stats.put(rank, 0);
        }
        return stats;
    }

}
