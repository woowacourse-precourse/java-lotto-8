package lotto.domain;

import java.util.EnumMap;
import java.util.Map;
import lotto.common.LottoConstants;

public class LottoResult {
    private final Map<LottoRank, Integer> rankCounts;

    public LottoResult() {
        this.rankCounts = new EnumMap<>(LottoRank.class);
        initializeRankCounts();
    }

    private void initializeRankCounts() {
        for (LottoRank rank : LottoRank.values()) {
            if (rank.isWinning()) {
                rankCounts.put(rank, 0);
            }
        }
    }

    public void addRank(LottoRank rank) {
        if (rank.isWinning()) {
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }
    }

    public int getCountByRank(LottoRank rank) {
        return rankCounts.get(rank);
    }

    public PrizeMoney calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .map(entry -> entry.getKey().calculatePrize(entry.getValue()))
                .reduce(LottoConstants.ZERO, PrizeMoney::add);
    }

    public ProfitRate calculateProfitRate(Money investment) {
        return investment.calculateProfitRate(calculateTotalPrize());
    }
}
