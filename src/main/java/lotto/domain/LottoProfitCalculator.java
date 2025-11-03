package lotto.domain;

import java.util.HashMap;

public class LottoProfitCalculator {
    public static double calculateProfitRate(HashMap<LottoRank, Integer> matchResult, int purchaseAmount) {
        int totalReward = calculateTotalReward(matchResult);
        return ((double) totalReward / purchaseAmount) * 100;
    }

    private static int calculateTotalReward(HashMap<LottoRank, Integer> matchResult) {
        return matchResult.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getReward() * entry.getValue())
                .sum();
    }
}
