package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoStatistics {
    private final Map<LottoRank, Integer> statistics = new EnumMap<>(LottoRank.class);

    public LottoStatistics(List<LottoRank> results) {
        for (LottoRank rank : LottoRank.values()) {
            statistics.put(rank, 0);
        }

        for (LottoRank rank : results) {
            statistics.put(rank, statistics.get(rank) + 1);
        }
    }

    public Map<LottoRank, Integer> getStatistics() {
        return statistics;
    }

    public int getCount(LottoRank rank) {
        return statistics.getOrDefault(rank, 0);
    }
}