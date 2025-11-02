package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class ProfitRateCalculator {
    public static double calculateProfitRate(LottoStatistics statistics, int purchaseAmount) {
        if (purchaseAmount == 0) return 0;

        long totalPrize = 0;

        for (Map.Entry<LottoRank, Integer> entry : statistics.getStatistics().entrySet()) {
            LottoRank rank = entry.getKey();
            int count = entry.getValue();

            int prize = rank.getPrize();
            totalPrize += (long) prize * count;
        }

        double rate = ((double) totalPrize / purchaseAmount) * 100;
        return Math.round(rate * 10.0) / 10.0;
    }
}