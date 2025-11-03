package lotto.domain;

import lotto.constants.LottoConstants;

public enum Rank {
    FIRST(6, false, LottoConstants.FIRST_PRIZE),
    SECOND(5, true, LottoConstants.SECOND_PRIZE),
    THIRD(5, false, LottoConstants.THIRD_PRIZE),
    FOURTH(4, false, LottoConstants.FOURTH_PRIZE),
    FIFTH(3, false, LottoConstants.FIFTH_PRIZE),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean hasBonus;
    private final long prize;

    Rank(int matchCount, boolean hasBonus, long prize) {
        this.matchCount = matchCount;
        this.hasBonus = hasBonus;
        this.prize = prize;
    }

    public static Rank determineRank(int matchCount, boolean hasBonus) {
        for (Rank rank : values()) {
            if (rank.matchCount == matchCount && rank.hasBonus == hasBonus) {
                return rank;
            }
        }
        return NONE;
    }

    public long getPrize() {
        return prize;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean hasBonus() {
        return hasBonus;
    }
}

