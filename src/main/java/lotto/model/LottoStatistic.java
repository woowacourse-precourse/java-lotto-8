package lotto.model;

import static lotto.model.Constants.HUNDRED;
import static lotto.model.Constants.ZERO;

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
        statistic.put(Rank.MATCH_THREE, ZERO);
        statistic.put(Rank.MATCH_FOUR, ZERO);
        statistic.put(Rank.MATCH_FIVE, ZERO);
        statistic.put(Rank.MATCH_FIVE_AND_BONUS, ZERO);
        statistic.put(Rank.MATCH_SIX, ZERO);

        return statistic;
    }

    public double totalPrizeRate(Map<Rank, Integer> rank, int purchaseAmount) {
        double totalPrize = ZERO;
        for (Rank rankKey : rank.keySet()) {
            totalPrize += rankKey.getPrize() * rank.get(rankKey);
        }

        return totalPrize / purchaseAmount * HUNDRED;
    }
}
