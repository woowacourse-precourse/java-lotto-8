package lotto;

public enum Rank {
    FIRST(1, 2_000_000_000L),
    SECOND(2, 30_000_000L),
    THIRD(3, 1_500_000L),
    FOURTH(4, 50_000L),
    FIFTH(5, 5_000L),
    NONE(0, 0L);


    private final int order;
    private final long prize;

    Rank(int order, long prize) {
        this.order = order;
        this.prize = prize;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && bonusMatched) {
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
        return NONE;
    }

    public int order() {
        return order;
    }

    public long prize() {
        return prize;
    }
}
