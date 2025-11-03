package lotto.domain;

import java.util.EnumMap;

public class LottoResult {

    private final EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);
    public LottoResult() {
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    public void add(Rank r) {
        counts.put(r, counts.get(r) + 1);
    }

    public int get(Rank r) {
        return counts.getOrDefault(r, 0);
    }

    public long totalPrize() {
        long sum = 0;
        for (Rank r : Rank.values()) sum += (long) get(r) * r.prize;
        return sum;
    }

}
