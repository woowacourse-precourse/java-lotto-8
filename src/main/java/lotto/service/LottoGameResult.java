package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class LottoGameResult {
    private final List<Lotto> tickets;
    private final Map<Rank, Integer> counts;
    private final long totalPrize;
    private final double yield;

    public LottoGameResult(final List<Lotto> tickets,
                           final Map<Rank, Integer> counts,
                           final long totalPrize,
                           final double yield) {
        this.tickets = tickets;
        this.counts = counts;
        this.totalPrize = totalPrize;
        this.yield = yield;
    }

    public List<Lotto> tickets() {
        return tickets;
    }

    public Map<Rank, Integer> counts() {
        return counts;
    }

    public long totalPrize() {
        return totalPrize;
    }

    public double yield() {
        return yield;
    }
}
