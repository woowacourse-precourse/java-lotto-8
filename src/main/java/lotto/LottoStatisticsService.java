package lotto;

import java.util.Map;

public class LottoStatisticsService {

    public int calculateTotalPrizeMoney(Map<Rank, Integer> statistics) {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    public double calculateProfitRate(Payment payment, Map<Rank, Integer> statistics) {
        int totalPrizeMoney = calculateTotalPrizeMoney(statistics);
        double profitRate = (double) totalPrizeMoney / payment.getAmount() * 100;
        return Math.round(profitRate * 10) / 10.0;
    }
}