package lotto.domain.entity;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class Statistics {

    private final EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public void add(Rank rank) {
        counts.merge(rank, 1, Integer::sum);
    }

    public Map<Rank, Integer> getCounts() {
        return Collections.unmodifiableMap(counts);
    }

    public long totalPrize() {
        long sum = 0L;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            sum += e.getKey().getPrize() * e.getValue();
        }
        return sum;
    }
}
