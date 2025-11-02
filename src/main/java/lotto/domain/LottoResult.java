package lotto.domain;

import lotto.Lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public LottoResult() {
        for (Rank r : Rank.values()) counts.put(r, 0);
    }

    public void accumulate(List<Lotto> tickets, WinningNumbers winning) {
        for (Lotto t : tickets) {
            int match = winning.countMatch(t.getNumbers());
            boolean bonus = winning.bonusMatch(t.getNumbers());
            Rank rank = Rank.of(match, bonus);
            counts.put(rank, counts.get(rank) + 1);
        }
    }

    public int count(Rank r) {
        return counts.get(r);
    }

    public double yieldPercent(int spent) {
        long gain = 0;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            gain += (long) e.getKey().prize * e.getValue();
        }
        if (spent == 0) return 0.0;
        return (gain * 100.0) / spent;
    }
}
