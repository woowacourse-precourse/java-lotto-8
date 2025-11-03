package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.ResultEvaluator;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class ResultAggregator {
    private ResultAggregator() {
    }

    public static Map<Rank, Integer> aggregate(final List<Lotto> tickets,
                                               final List<Integer> winning,
                                               final int bonus) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Lotto ticket : tickets) {
            Rank rank = ResultEvaluator.evaluate(ticket, winning, bonus);
            counts.put(rank, counts.getOrDefault(rank, 0) + 1);
        }
        return counts;
    }
}
