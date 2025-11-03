package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Result {

    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public Result() {
        for (Rank r : Rank.values()) counts.put(r, 0);
    }

    public void add(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    public int countOf(Rank rank) {
        return counts.get(rank);
    }

    public long totalPrize() {
        long sum = 0;
        for (var e : counts.entrySet()) sum += (long) e.getKey().prize() * e.getValue();
        return sum;
    }

    public String yieldPercent(int spent) {
        double rate = (double) totalPrize() / spent * 100.0;
        return String.format("%.1f%%", Math.round(rate * 10) / 10.0);
    }

    public Map<Rank, Integer> counts() {
        return Map.copyOf(counts);
    }
}
