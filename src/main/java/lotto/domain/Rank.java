package lotto.domain;

import java.util.Arrays;
import lotto.domain.WinningLotto.MatchResult;

/**
 * 당첨 등수
 */
public enum Rank {

    FIRST(6, false, 2_000_000_000, "6개 일치"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000, "5개 일치"),
    FOURTH(4, false, 50_000, "4개 일치"),
    FIFTH(3, false, 5_000, "3개 일치"),
    NONE(0, false, 0, "");

    private final int matchCount;
    private final boolean bonusMatch;
    private final int prize;
    private final String description;

    Rank(int matchCount, boolean bonusMatch, int prize, String description) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
        this.description = description;
    }

    public static Rank valueOf(MatchResult result) {
        return Arrays.stream(values())
                .filter(rank -> rank.isSame(result))
                .findFirst()
                .orElse(NONE);
    }

    private boolean isSame(MatchResult result) {
        if (this == SECOND) {
            return result.matchCount() == this.matchCount && result.bonusMatch();
        }
        return result.matchCount() == this.matchCount && !result.bonusMatch();
    }

    public int prize() {
        return prize;
    }

    public boolean isWinning() {
        return this != NONE;
    }

    public int matchCount() {
        return matchCount;
    }

    public String description() {
        return description;
    }

    public boolean bonusMatch() {
        return bonusMatch;
    }

    public long calculatePrize(int count) {
        return (long) prize * count;
    }
}
