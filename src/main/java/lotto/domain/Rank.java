package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    NONE(0, false, 0L);

    private final int matched;
    private final boolean bonus;
    private final long prize;

    Rank(int matched, boolean bonus, long prize) {
        this.matched = matched;
        this.bonus = bonus;
        this.prize = prize;
    }

    public static Rank findRank(int matched, boolean bonusMatched) {
        if (matched == 6) {
            return FIRST;
        }
        if (matched == 5 && bonusMatched) {
            return SECOND;
        }
        if (matched == 5) {
            return THIRD;
        }
        if (matched == 4) {
            return FOURTH;
        }
        if (matched == 3) {
            return FIFTH;
        }
        return NONE;
    }

    public long getPrize() {
        return prize;
    }
}
