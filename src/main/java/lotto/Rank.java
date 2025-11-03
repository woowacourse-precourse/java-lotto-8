package lotto;

public enum Rank {
    FIRST(1, 2_000_000_000L),
    SECOND(2, 30_000_000L),
    THIRD(3, 1_500_000L),
    FOURTH(4, 50_000L),
    FIFTH(5, 5_000L),
    NO_RANK(0, 0L);

    private final int rank;
    private final long prize;

    Rank(int rank, long prize) {
        this.rank = rank;
        this.prize = prize;
    }

    public long getPrize() {
        return prize;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return NO_RANK;
    }
}
