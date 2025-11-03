package lotto.record;

import lotto.enums.Rank;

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

    public int count(Rank rank) {
        return counts.get(rank);
    }

    public long total() {
        long sum = 0;
        for (Rank r : Rank.values()) {
            sum += (long) counts.get(r) * r.prize();
        }
        return sum;
    }
}
