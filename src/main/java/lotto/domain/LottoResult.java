package lotto.domain;

import java.util.EnumMap;

public class LottoResult {
    private final EnumMap<Rank, Integer> rankCount;
    private final double yield;

    public LottoResult(EnumMap<Rank, Integer> rankCount, double yield) {
        this.rankCount = rankCount;
        this.yield = yield;
    }

    public EnumMap<Rank, Integer> getRankCount() {
        return rankCount;
    }

    public double getYield() {
        return yield;
    }
}