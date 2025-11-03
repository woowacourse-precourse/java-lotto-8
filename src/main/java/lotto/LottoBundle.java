package lotto;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoBundle {
    private final List<Lotto> tickets;

    private LottoBundle(List<Lotto> tickets) {
        this.tickets = List.copyOf(tickets);
    }

    public static LottoBundle of(List<Lotto> tickets) {
        return new LottoBundle(tickets);
    }

    public int size() {
        return tickets.size();
    }

    public List<Lotto> tickets() {
        return tickets;
    }

    /** 당첨 결과 집계 */
    public Result evaluate(WinningNumbers winning) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Lotto t : tickets) {
            int matched = winning.matchedCount(t);
            boolean bonusHit = (matched == 5) && winning.isBonusHit(t);
            Rank rank = Rank.of(matched, bonusHit);
            counts.put(rank, counts.getOrDefault(rank, 0) + 1);
        }
        return Result.of(counts);
    }
}
