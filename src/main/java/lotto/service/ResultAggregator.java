package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class ResultAggregator {
    private ResultAggregator() {}

    public static Map<Rank, Integer> aggregate(final List<Lotto> tickets,
                                               final List<Integer> winning,
                                               final int bonus) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
