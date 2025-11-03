package lotto.domain;

public enum Rank {
    FIFTH(3, 5_000, false),
    FOURTH(4, 50_000, false),
    THIRD(5, 1_500_000, false),
    SECOND(5, 30_000_000, true),
    FIRST(6, 2_000_000_000, false),
    NONE(0, 0, false);

    private final int matchedNumberCount;
    private final long prize;
    private final boolean hasBonusNumber;

    Rank(int matchedNumberCount, long prize, boolean hasBonusNumber) {
        this.matchedNumberCount = matchedNumberCount;
        this.prize = prize;
        this.hasBonusNumber = hasBonusNumber;
    }

    public static Rank rank(int matchedNumberCount, boolean hasBonusNumber) {
        if (matchedNumberCount == 6)
            return FIRST;
        if (matchedNumberCount == 5 && hasBonusNumber)
            return SECOND;
        if (matchedNumberCount == 5)
            return THIRD;
        if (matchedNumberCount == 4)
            return FOURTH;
        if (matchedNumberCount == 3)
            return FIFTH;

        return NONE;
    }

    public long addPrize(long currentPrize) {
        return currentPrize + this.prize;
    }

    public int getMatchedNumberCount() {
        return matchedNumberCount;
    }

    public long getPrize() {
        return prize;
    }

    public boolean hasBonusNumber() {
        return hasBonusNumber;
    }
}
