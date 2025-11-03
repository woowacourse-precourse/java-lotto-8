// lotto/domain/Result.java
package lotto.domain;
import lotto.Lotto;

import java.util.*;

public class Result {
    private final Map<Rank,Integer> counts = new EnumMap<>(Rank.class);
    private final int purchase;

    public Result(List<Lotto> tickets, WinningNumbers win, int purchase) {
        this.purchase = purchase;
        for (Lotto t : tickets) {
            int match = (int) t.getNumbers().stream().filter(win.lotto().getNumbers()::contains).count();
            boolean bonus = t.getNumbers().contains(win.bonus());
            Rank r = Rank.of(match, bonus);
            counts.merge(r, 1, Integer::sum);
        }
    }
    public Map<Rank,Integer> counts() { return Collections.unmodifiableMap(counts); }
    public long totalPrize() {
        return counts.entrySet().stream().mapToLong(e -> (long)e.getKey().prize * e.getValue()).sum();
    }
    public double yield() { return totalPrize() * 100.0 / purchase; }
}
