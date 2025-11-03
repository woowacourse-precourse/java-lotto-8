package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Long> map = new EnumMap<>(Rank.class);

    public LottoResult() {
        for (Rank r : Rank.values()) {
            map.put(r, 0L);
        }
    }

    public void accumulate(Rank rank) {
        map.put(rank, map.get(rank) + 1);
    }

    public long getCount(Rank rank) {
        return map.get(rank);
    }

    public long totalPrize() {
        return map.entrySet().stream()
                .mapToLong(e -> e.getKey().getPrize() * e.getValue())
                .sum();
    }

    public double getYield(long purchaseAmount) {
        if (purchaseAmount <= 0) {
            return 0.0;
        }
        return (double) totalPrize() / purchaseAmount;
    }

    public Map<Rank, Long> snapshot() {
        return Map.copyOf(map);
    }
}
