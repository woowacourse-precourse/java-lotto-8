package lotto.model;

import lotto.Lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Result {
    private final Map<Rank, Integer> counts;
    private final long totalPrize;

    private Result(Map<Rank, Integer> counts, long totalPrize) {
        this.counts = Collections.unmodifiableMap(counts);
        this.totalPrize = totalPrize;
    }

    public static Result calculate(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> map = new EnumMap<>(Rank.class);
        Set<Integer> winners = new HashSet<>(winning.getWinningLotto().getNumbers());

        for (Lotto lotto : lottos) {
            int matches = (int) lotto.getNumbers().stream().filter(winners::contains).count();
            boolean bonusMatch = lotto.getNumbers().contains(winning.getBonusNumber());
            Rank rank = Rank.of(matches, bonusMatch);
            map.put(rank, map.getOrDefault(rank, 0) + 1);
        }

        long total = 0;
        for (Map.Entry<Rank, Integer> e : map.entrySet()) {
            total += (long) e.getKey().prize() * e.getValue();
        }
        return new Result(map, total);
    }

    public int countOf(Rank rank) {
        return counts.getOrDefault(rank, 0);
    }

    public long totalPrize() {
        return totalPrize;
    }
}
