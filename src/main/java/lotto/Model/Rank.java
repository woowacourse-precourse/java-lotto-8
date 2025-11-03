package lotto.Model;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    Rank(int matchCount, boolean isBonusMatched, int prize) {
        this.matchCount = matchCount;
        this.matchBonus = isBonusMatched;
        this.prize = prize;
    }

    private final int matchCount;
    private final boolean matchBonus;
    private final int prize;

    public static Rank getMatchRank(int matchCount, boolean isBonusMatched) {
        return Arrays.stream(values())
            .filter(rank -> rank.matchCount == matchCount)
            .filter(rank -> !rank.matchBonus || rank.matchBonus == isBonusMatched)
            .findAny()
            .orElse(MISS);
    }

    public int getMatchCount() {
        return matchCount;
    }
    public boolean getMatchBonus() {
        return matchBonus;
    }
    public int getPrizeMoney() {
        return prize;
    }
    public String getPrizeMoneyFormatted() {
        return String.format("%,d", prize);
    }
}
