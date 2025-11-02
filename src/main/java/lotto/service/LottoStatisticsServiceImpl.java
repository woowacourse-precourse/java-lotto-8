package lotto.service;

import lotto.Payment;
import lotto.Rank;

import java.util.Map;

public class LottoStatisticsServiceImpl implements LottoStatisticsService {
    private static final int PERCENTAGE = 100;
    private static final double ROUNDING_SCALE = 10.0;

    @Override
    public int calculateTotalPrizeMoney(Map<Rank, Integer> statistics) {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    @Override
    public double calculateProfitRate(Payment payment, Map<Rank, Integer> statistics) {
        int totalPrizeMoney = calculateTotalPrizeMoney(statistics);
        double profitRate = (double) totalPrizeMoney / payment.getAmount() * PERCENTAGE;
        return Math.round(profitRate * ROUNDING_SCALE) / ROUNDING_SCALE;
    }
}