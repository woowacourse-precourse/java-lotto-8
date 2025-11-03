package lotto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public enum LottoRank {
    FIRST(1, 6, false, 2000000000),
    SECOND(2, 5, true, 30000000),
    THIRD(3, 5, false, 1500000),
    FOURTH(4, 4, false, 50000),
    FIFTH(5, 3, false, 5000),
    NONE(0, 0, false, 0);

    private final int rank;
    private final int matchedCount;
    private final boolean isMatchedBonus;
    private final int prize;

    LottoRank(int rank, int matchedCount, boolean isMatchedBonus, int prize) {
        this.rank = rank;
        this.matchedCount = matchedCount;
        this.isMatchedBonus = isMatchedBonus;
        this.prize = prize;
    }

    public int getRank() {
        return rank;
    }

    public int getMatchedCount() {
        return matchedCount;
    }

    public boolean isMatchedBonus() {
        return isMatchedBonus;
    }

    public int getPrize() {
        return prize;
    }

    public static LottoRank find(int matchedCount, boolean isMatchedBonus) {
        return Arrays.stream(LottoRank.values())
                .filter(lottoRank -> lottoRank.matchedCount == matchedCount &&
                        lottoRank.isMatchedBonus == isMatchedBonus)
                .findFirst()
                .orElse(LottoRank.NONE);
    }

    public static List<LottoRank> orderedByLowest() {
        return Arrays.stream(values())
                .filter(rank -> rank != NONE)
                .sorted(Comparator.comparingInt(LottoRank::getRank).reversed())
                .toList();
    }
}
