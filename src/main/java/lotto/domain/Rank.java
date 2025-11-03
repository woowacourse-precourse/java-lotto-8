package lotto.domain;

import java.util.Arrays;
import lotto.domain.WinningLotto.MatchResult;

/**
 * 당첨 등수
 */
public enum Rank {

    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean bonusMatch;
    private final int prize;

    Rank(int matchCount, boolean bonusMatch, int prize) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
    }

    /**
     * MatchResult로부터 등수를 반환
     */
    public static Rank valueOf(MatchResult result) {
        return Arrays.stream(values())
                .filter(rank -> rank.isSame(result))
                .findFirst()
                .orElse(NONE);
    }

    /**
     * 등수 조건 일치 여부 판단
     */
    private boolean isSame(MatchResult result) {
        if (this == SECOND) {
            return result.matchCount() == this.matchCount
                    && result.bonusMatch();
        }
        return result.matchCount() == this.matchCount
                && result.bonusMatch() == this.bonusMatch;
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
