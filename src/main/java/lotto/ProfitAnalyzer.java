package lotto;

import java.util.Map;

public class ProfitAnalyzer {

    private static final int FIRST_PRIZE = 2000000000;
    private static final int SECOND_PRIZE = 30000000;
    private static final int THIRD_PRIZE = 1500000;
    private static final int FOURTH_PRIZE = 50000;
    private static final int FIFTH_PRIZE = 5000;


    public double getProfitRate(Map<String, Integer> rankCount, int money){
        double profitRate = 0;

        profitRate = (double) calculateProfit(rankCount) / money * 100;

        return Math.round(profitRate * 100) / 100.0;
    }

    public long calculateProfit(Map<String, Integer> rankCount){
        long totalPrize = 0;

        totalPrize += rankCount.getOrDefault("1", 0) * FIRST_PRIZE;
        totalPrize += rankCount.getOrDefault("2", 0) * SECOND_PRIZE;
        totalPrize += rankCount.getOrDefault("3", 0) * THIRD_PRIZE;
        totalPrize += rankCount.getOrDefault("4", 0) * FOURTH_PRIZE;
        totalPrize += rankCount.getOrDefault("5", 0) * FIFTH_PRIZE;

        return totalPrize;
    }
}
