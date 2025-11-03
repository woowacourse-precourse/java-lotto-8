package lotto.service;

import java.util.Map;
import lotto.model.RankType;

public class ProfitCalculator {
    private static final Map<RankType, Integer> PRIZE_TABLE = Map.of(
            RankType.FIRST, 2_000_000_000,
            RankType.SECOND, 30_000_000,
            RankType.THIRD, 1_500_000,
            RankType.FOURTH, 50_000,
            RankType.FIFTH, 5_000,
            RankType.NONE, 0
    );

    public static double calculateProfitRate(Map<RankType, Integer> result, int purchaseAmount) {
        long totalPrize = 0;

        for (RankType rank : result.keySet()) {
            totalPrize += (long) PRIZE_TABLE.get(rank) * result.get(rank);
        }

        double profitRate = ((double) totalPrize / purchaseAmount) * 100;
        return Math.round(profitRate * 10) / 10.0;
    }
}
