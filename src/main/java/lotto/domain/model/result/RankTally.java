package lotto.domain.model.result;

import lotto.domain.model.Tickets;
import lotto.domain.model.WinningNumbers;
import lotto.domain.policy.RankingPolicy;
import lotto.domain.rule.Rank;

import java.util.EnumMap;
import java.util.Map;

import static java.util.stream.Collectors.*;

public class RankTally {
    private static final long DEFAULT_RANK_COUNT = 0L;

    private final Map<Rank, Long> counts;

    private RankTally(Map<Rank, Long> counts) {
        this.counts = Map.copyOf(counts);
    }

    public static RankTally from(Tickets tickets, WinningNumbers winningNumbers, RankingPolicy policy) {
        var grouped = tickets.asList().stream()
                .map(t -> policy.decide(t, winningNumbers))
                .collect(groupingBy(r -> r, () -> new EnumMap<>(Rank.class), counting()));
        for (Rank r : Rank.values()) {
            grouped.putIfAbsent(r, DEFAULT_RANK_COUNT);
        }
        return new RankTally(grouped);
    }

    public long countOf(Rank rank) {
        return counts.getOrDefault(rank, DEFAULT_RANK_COUNT);
    }

    public Map<Rank, Long> asMap() {
        return counts;
    }
}
