package lotto.domain;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

public enum WinningRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FORTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final Integer matchCount;
    private final Boolean hasBonusMatch;
    private final Integer prizeMoney;

    WinningRank(Integer matchCount, Boolean hasBonusMatch, Integer prizeMoney) {
        this.matchCount = matchCount;
        this.hasBonusMatch = hasBonusMatch;
        this.prizeMoney = prizeMoney;
    }

    public static WinningRank getWinningRank(Integer matchCount, Boolean hasBonusMatch) {
        WinningRank[] ranks = WinningRank.values();
        Optional<WinningRank> winningRank = Arrays.stream(ranks).filter(
                rank -> rank.isSameRank(matchCount, hasBonusMatch)
        ).findFirst();

        return winningRank.orElse(WinningRank.NONE);
    }

    private boolean isSameRank(Integer matchCount, Boolean hasBonusMatch) {
        return Objects.equals(this.matchCount, matchCount) && Objects.equals(this.hasBonusMatch, hasBonusMatch);
    }
}
