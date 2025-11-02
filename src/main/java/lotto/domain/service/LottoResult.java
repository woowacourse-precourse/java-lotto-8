package lotto.domain.service;

import lotto.domain.draw.Rank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> resultMap = new EnumMap<>(Rank.class);

    public LottoResult(List<Rank> ranks) {
        for (Rank rank : Rank.values()) {
            resultMap.put(rank, 0);
        }
        ranks.forEach(rank -> resultMap.put(rank, resultMap.get(rank) + 1));
    }

    public int getCountByRank(Rank rank) {
        return resultMap.getOrDefault(rank, 0);
    }

    public Map<Rank, Integer> getStatistics() {
        return resultMap;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = resultMap.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
        double rawRate = (double) totalPrize / purchaseAmount * 100;

        return BigDecimal.valueOf(rawRate)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
