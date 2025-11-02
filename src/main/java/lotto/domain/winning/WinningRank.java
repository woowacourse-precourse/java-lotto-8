package lotto.domain.winning;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public enum WinningRank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FORTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    NONE(0, false, 0L);

    private final Integer matchCount;
    private final Boolean hasBonusMatch;
    private final Long prizeMoney;

    WinningRank(Integer matchCount, Boolean hasBonusMatch, Long prizeMoney) {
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

    public Long getPrizeMoney() {
        return prizeMoney;
    }

    public static List<WinningRank> getPrintableRanks() {
        return Arrays.stream(values())
                .filter(WinningRank::isPrintable)
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    private boolean isPrintable() {
        return this != NONE;
    }

    @Override
    public String toString() {
        DecimalFormat prizeFormatter = new DecimalFormat("###,###");
        StringBuilder sb = new StringBuilder();

        sb.append(matchCount).append("개 일치");
        if (hasBonusMatch) {
            sb.append(", 보너스 볼 일치");
        }
        sb.append(" (").append(prizeFormatter.format(prizeMoney)).append("원)");

        return sb.toString();
    }
}
