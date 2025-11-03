package lotto.domain;

import java.util.HashMap;
import java.util.Map;

public class Ranking {

    private final Map<Rank, Integer> counts = new HashMap<>();
    private final int money;

    public Ranking(int money) {
        this.money = money;
        counts.put(Rank.FIRST, 0);
        counts.put(Rank.SECOND, 0);
        counts.put(Rank.THIRD, 0);
        counts.put(Rank.FOURTH, 0);
        counts.put(Rank.FIFTH, 0);
        counts.put(Rank.NONE, 0);
    }

    public void add(Rank rank) {
        int current = 0;
        if (counts.containsKey(rank)) {
            current = counts.get(rank);
        }
        counts.put(rank, current + 1);
    }

    public String format(Rank rank) {
        if (rank == Rank.NONE) {
            return "";
        }
        int count = 0;
        if (counts.containsKey(rank)) {
            count = counts.get(rank);
        }
        return rank.getMessage() + " - " + count + "개";
    }

    public double profitRate() {
        long total = 0;
        for (Map.Entry<Rank, Integer> entry : counts.entrySet()) {
            Rank r = entry.getKey();
            int c = entry.getValue();
            total += (long) c * r.getPrize();
        }
        double rate = (double) total / money * 100.0;
        rate = Math.round(rate * 10.0) / 10.0; // 소수점 1자리 반올림
        return rate;
    }

    public Map<Rank, Integer> getCounts() {
        return counts;
    }
}
