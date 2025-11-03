package lotto;

import java.util.EnumMap;
import java.util.Map;

public record LottoSummary(Map<Rank, Integer> countByRank) {
    private static final int ZERO = 0;

    public LottoSummary {
        EnumMap<Rank, Integer> copied = new EnumMap<>(countByRank);
        countByRank = Map.copyOf(copied);
    }

    public int countOf(Rank rank) {
        return countByRank.getOrDefault(rank, ZERO);
    }
}
