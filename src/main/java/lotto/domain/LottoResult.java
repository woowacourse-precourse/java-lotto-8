package lotto.domain;

import java.util.EnumMap;

public class LottoResult {
    private static final int INITIAL_COUNT = 0;
    private static final int COUNT_INCREMENT = 1;
    private final EnumMap<Rank, Integer> result;

    public LottoResult() {
        this.result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, INITIAL_COUNT);
        }
    }

    public void incrementRankCount(Rank rank) {
        result.put(rank, result.get(rank) + COUNT_INCREMENT);
    }

    public int getCount(Rank rank) {
        return result.get(rank);
    }

    public Money totalPrize() {
        Money totalPrize = Money.defaultMoney();
        for (Rank rank : result.keySet()) {
            totalPrize = totalPrize.sum(getPrize(rank));
        }
        return totalPrize;
    }

    private Money getPrize(Rank rank) {
        return rank.calculatePrize(result.get(rank));
    }

}
