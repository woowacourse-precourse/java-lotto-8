package lotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoStatistics {
    private final Map<Prize, Integer> statistics;

    public LottoStatistics(Map<Prize, Integer> statistics) {
        this.statistics = new EnumMap<>(statistics);
    }

    public int getCount(Prize prize) {
        return statistics.getOrDefault(prize, 0);
    }

    public int getTotalPrize() {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeAmount() * entry.getValue())
                .sum();
    }

    public Map<Prize, Integer> getStatistics() {
        return new EnumMap<>(statistics);
    }
}
