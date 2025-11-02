package lotto.domain;

import java.util.Map;

public class ProfitCalculator {

    public static double calculateProfitRate(Map<LottoRank, Integer> result, int purchaseAmount) {
        long totalReward = result.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getReward() * entry.getValue())
                .sum();

        double profitRate = (double) totalReward / purchaseAmount * 100;

        return Math.round(profitRate * 100) / 100.0;
    }
}
