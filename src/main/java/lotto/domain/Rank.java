package lotto.domain;

import java.util.Arrays;
import lotto.constant.LottoConstants;

public enum Rank {
    FIRST(6, false, LottoConstants.FIRST_PRIZE),
    SECOND(5, true, LottoConstants.SECOND_PRIZE),
    THIRD(5, false, LottoConstants.THIRD_PRIZE),
    FOURTH(4, false, LottoConstants.FOURTH_PRIZE),
    FIFTH(3, false, LottoConstants.FIFTH_PRIZE),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean bonusMatch;
    private final int prize;

    Rank(int matchCount, boolean bonusMatch, int prize) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> rank.bonusMatch == bonusMatch)
                .findFirst()
                .orElse(NONE);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isBonusMatch() {
        return bonusMatch;
    }

    public int getPrize() {
        return prize;
    }
}
