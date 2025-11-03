package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.enums.LottoRank;

public class LottoResult {
    public static final int DEFAULT_COUNT = 1;
    private final Map<LottoRank, Integer> rankCounts;

    private LottoResult(List<LottoRank> ranks) {
        this.rankCounts = countRanks(ranks);
    }

    public static LottoResult from(final List<LottoRank> ranks) {
        return new LottoResult(ranks);
    }

    public int getCountByRank(final LottoRank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public long calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> calculatePrize(entry.getKey(), entry.getValue()))
                .sum();
    }

    private Map<LottoRank, Integer> countRanks(final List<LottoRank> ranks) {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        ranks.forEach(rank -> counts.merge(rank, DEFAULT_COUNT, Integer::sum));
        return counts;
    }

    private long calculatePrize(final LottoRank rank, final int count) {
        return (long) rank.getPrize() * count;
    }
}
