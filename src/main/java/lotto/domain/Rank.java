package lotto.domain;

import java.util.Set;

public enum Rank {

    NONE(0, 0, false),
    FIRST(6, 2_000_000_000, false),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000, false),
    FOURTH(4, 50_000, false),
    FIFTH(3, 5_000, false),
    ;

    private static final Set<Rank> WITHOUT_BONUS_RANK = Set.of(FIRST, THIRD, FOURTH, FIFTH);

    private final int matchingCount;
    private final int prizeAmount;
    private final boolean requiresBonusNumber;

    Rank(int matchingCount, int prizeAmount, boolean requiresBonusNumber) {
        this.matchingCount = matchingCount;
        this.prizeAmount = prizeAmount;
        this.requiresBonusNumber = requiresBonusNumber;
    }

    public static Rank findRank(int matchingCount, boolean hasBonusNumber) {
        if (matchesSecondRank(matchingCount, hasBonusNumber)) {
            return SECOND;
        }
        return WITHOUT_BONUS_RANK.stream()
                .filter(value -> value.matchingCount == matchingCount)
                .findFirst()
                .orElse(NONE);
    }

    private static boolean matchesSecondRank(int matchingCount, boolean hasBonusNumber) {
        return matchingCount == SECOND.matchingCount
                && hasBonusNumber;
    }

    public int getMatchingCount() {
        return matchingCount;
    }

    public int getPrizeAmount() {
        return prizeAmount;
    }

    public boolean requiresBonusNumber() {
        return requiresBonusNumber;
    }
}
