package lotto.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoStatistic {
    private final List<Lotto> lottoBundle;

    public LottoStatistic(List<Lotto> lottoBundle) {
        this.lottoBundle = lottoBundle;
    }

    public Map<Rank, Integer> findRank(List<Integer> winningNumber, int bonusNumber) {
        Map<Rank, Integer> statistic = createStatistic();

        for (Lotto lotto : lottoBundle) {
            int matchCount = lotto.matchNumber(winningNumber);
            boolean bonus = lotto.includeBonusNumber(bonusNumber);

            Rank rank = Rank.findRank(matchCount, bonus);

            if (rank != null) {
                statistic.put(rank, statistic.getOrDefault(rank, 0) + 1);
            }
        }
        return statistic;
    }

    private Map<Rank, Integer> createStatistic() {
        Map<Rank, Integer> statistic = new HashMap<>();
        statistic.put(Rank.MATCH_THREE, 0);
        statistic.put(Rank.MATCH_FOUR, 0);
        statistic.put(Rank.MATCH_FIVE, 0);
        statistic.put(Rank.MATCH_FIVE_AND_BONUS, 0);
        statistic.put(Rank.MATCH_SIX, 0);

        return statistic;
    }

    public double totalPrizeRate(Map<Rank, Integer> rank, int purchaseAmount) {
        double totalPrize = 0;
        for (Rank rankKey : rank.keySet()) {
            totalPrize += rankKey.getPrize() * rank.get(rankKey);
        }

        return totalPrize / purchaseAmount * 100;
    }
}
