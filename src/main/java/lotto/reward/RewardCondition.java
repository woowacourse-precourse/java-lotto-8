package lotto.reward;

public enum RewardCondition {
    FIRST(6, 2_000_000_000L),
    SECOND(5, 30_000_000L),
    THIRD(5, 1_500_000L),
    FOURTH(4, 50_000L),
    FIFTH(3, 5_000L),
    MISS(0, 0L);

    private final int matchCount;
    private final long prize;

    RewardCondition(int matchCount, long prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    public static RewardCondition valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5) {
            if (hasBonus) {
                return SECOND;
            }
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return MISS;
    }

    public long getPrize() {
        return prize;
    }
}