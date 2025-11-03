package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public final class ResultEvaluator {
    public LottoResult evaluate(LottoTickets tickets, WinningLotto winning) {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (Lotto t : tickets.asList()) {
            LottoRank r = winning.rankOf(t);
            counts.put(r, counts.getOrDefault(r, 0) + 1);
        }
        return new LottoResult(counts);
    }
}
