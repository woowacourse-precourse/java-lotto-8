package lotto.enums;

import lotto.dto.MatchCount;

public enum WinningRecordStandard {
    NO_REWARD(0, 0),
    THREE(3, 5_000),
    FOUR(4, 50_000),
    FIVE(5, 1_500_000),
    FIVE_WITH_BONUS(5, 30_000_000),
    SIX(6, 2_000_000_000);

    private final int matchNum;
    private final long prize;

    WinningRecordStandard(int matchNum, long prize) {
        this.matchNum = matchNum;
        this.prize = prize;
    }

    public static WinningRecordStandard of(MatchCount matchCount) {
        if (matchCount.matchNum() == 3) {
            return THREE;
        }
        if (matchCount.matchNum() == 4) {
            return FOUR;
        }
        if (matchCount.matchNum() == 5 && !matchCount.isBonusMatched()) {
            return FIVE;
        }
        if (matchCount.matchNum() == 5) {
            return FIVE_WITH_BONUS;
        }
        if (matchCount.matchNum() == 6) {
            return SIX;
        }
        return NO_REWARD;
    }

    public int getMatchNum() {
        return matchNum;
    }

    public long getPrize() {
        return prize;
    }
}
