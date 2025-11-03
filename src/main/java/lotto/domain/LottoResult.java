package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private static final double ROUNDING_MULTIPLIER = 1000.0;
    private static final double ROUNDING_DIVISOR = 10.0;

    private final List<Rank> lottoResults;
    private final Money money;

    public LottoResult(List<Rank> lottoResults, Money money) {
        this.lottoResults = lottoResults;
        this.money = money;
    }

    public double calculateRateOfReturn() {
        double totalPrize = totalPrizeMoney();
        double amount = money.getAmount();

        return Math.round((totalPrize / amount) * ROUNDING_MULTIPLIER) / ROUNDING_DIVISOR;
    }

    private long totalPrizeMoney() {
        return lottoResults.stream()
                .mapToLong(Rank::getPrizeMoney)
                .sum();
    }

    public Map<Rank, Long> getSummary() {
        Map<Rank, Long> rankCounts = defaultSummary();
        lottoResults.forEach((rank) -> {
            if (rank != Rank.LOSE) {
                rankCounts.put(rank, rankCounts.get(rank) + 1);
            }
        });

        return rankCounts;
    }

    private Map<Rank, Long> defaultSummary() {
        Map<Rank, Long> rankCounts = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            if (rank != Rank.LOSE) {
                rankCounts.put(rank, 0L);
            }
        }
        return rankCounts;
    }
}
