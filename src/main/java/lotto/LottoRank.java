package lotto;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchingCount;
    private final boolean hasBonus;
    private final int prize;

    LottoRank(int matchingCount, boolean hasBonus, int prize) {
        this.matchingCount = matchingCount;
        this.hasBonus = hasBonus;
        this.prize = prize;
    }

    public static LottoRank valueOf(int matchingCount, boolean hasBonus) {
        if (matchingCount == 6) {
            return FIRST;
        }
        if (matchingCount == 5 && hasBonus) {
            return SECOND;
        }
        if (matchingCount == 5 && !hasBonus) {
            return THIRD;
        }
        if (matchingCount == 4) {
            return FOURTH;
        }
        if (matchingCount == 3) {
            return FIFTH;
        }
        return NONE;
    }

    public int getPrize() {
        return prize;
    }

    public int getMatchingCount() {
        return matchingCount;
    }

    public boolean hasBonus() {
        return hasBonus;
    }
}