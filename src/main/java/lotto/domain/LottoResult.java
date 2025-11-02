package lotto.domain;

import java.util.*;

public class LottoResult {
    private final Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
    private long totalPrize = 0;

    public LottoResult() {
    }

    public LottoResult(Map<LottoRank, Integer> initial) {
        if (initial == null) {
            return;
        }
        LottoRank[] ranks = LottoRank.values();
        for (int i = 0; i < ranks.length; i++) {
            LottoRank rank = ranks[i];
            if (!initial.containsKey(rank)) {
                continue;
            }
            Integer c = initial.get(rank);
            if (c == null) {
                continue;
            }
            if (c < 0) {
                throw new IllegalArgumentException("[ERROR] 개수는 음수가 될 수 없습니다.");
            }
            counts.put(rank, c);
            for (int j = 0; j < c; j++) {
                totalPrize += rank.getPrize();
            }
        }
    }

    public void record(LottoRank rank) {
        if (rank == null) {
            return;
        }
        int currentCount = 0;
        if (counts.containsKey(rank)) {
            currentCount = counts.get(rank);
        }
        counts.put(rank, currentCount + 1);
        totalPrize += rank.getPrize();
    }

    public int getCount(LottoRank rank) {
        if (!counts.containsKey(rank)) {
            return 0;
        }
        Integer v = counts.get(rank);
        if (v == null) {
            return 0;
        }
        return v;
    }

    public Map<LottoRank, Integer> counts() {
        return new EnumMap<>(counts);
    }

    public Map<LottoRank, Integer> getCounts() {
        return counts();
    }

    public long totalPrize() {
        return totalPrize;
    }

    public double profitRate(long purchaseAmount) {
        if (purchaseAmount <= 0) {
            return 0.0;
        }
        return (totalPrize * 100.0) / purchaseAmount;
    }
}