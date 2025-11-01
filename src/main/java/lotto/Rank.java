package lotto;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int match;
    private final boolean bonusMatch;
    private final int award;

    Rank(int match, boolean bonusMatch, int award) {
        this.match = match;
        this.bonusMatch = bonusMatch;
        this.award = award;
    }

    public int getAward() {
        return award;
    }

    public int getMatch() {
        return match;
    }

    public static Rank findBy(int match, boolean bonusMatch) {
        if (match == 6) return FIRST;
        if (match == 5 && bonusMatch) return SECOND;
        if (match == 5) return THIRD;
        if (match == 4) return FOURTH;
        if (match == 3) return FIFTH;
        return NONE;
    }
}
