package lotto.domain;

import lotto.constant.LottoMessages;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    private static final int WINNING_MIN_COUNT = 3;

    private final int matchCount;
    private final boolean requiresBonus;
    private final int prizeMoney;

    Rank(int matchCount, boolean requiresBonus, int prizeMoney) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prizeMoney = prizeMoney;
    }

    public static Rank of(int matchCount, boolean hasBonus) {
        if (matchCount < WINNING_MIN_COUNT) {
            return MISS;
        }
        return Arrays.stream(values())
                .filter(rank -> isMatchingCount(rank,matchCount))
                .filter(rank -> rank.isConditionMet(hasBonus))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(LottoMessages.invalidValueError(matchCount)));
    }

    private static boolean isMatchingCount(Rank rank, int matchCount) {
        return rank.matchCount == matchCount;
    }

    private boolean isConditionMet(boolean hasBonus) {
        if (!requiresBonus) {
            return true;
        }
        return hasBonus;
    }

    public Money calculatePrize(int matchCount) {
        return Money.from(prizeMoney * matchCount);
    }

    public int matchCount() {
        return matchCount;
    }

    public boolean isRequiresBonus() {
        return requiresBonus;
    }

    public int prizeMoney() {
        return prizeMoney;
    }
}
