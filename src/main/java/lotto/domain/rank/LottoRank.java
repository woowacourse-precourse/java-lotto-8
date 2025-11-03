package lotto.domain.rank;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean requireBonus;
    private final int prize;

    LottoRank(int matchCount, boolean requireBonus, int prize) {
        this.matchCount = matchCount;
        this.requireBonus = requireBonus;
        this.prize = prize;
    }

    public static LottoRank matchRank(int matchCount, boolean matchBonus) {
        for (LottoRank rank : values()) {
            if (rank.isMatch(matchCount, matchBonus)) {
                return rank;
            }
        }
        return NONE;
    }

    private boolean isMatch(int count, boolean bonus) {
        return this.matchCount == count && this.requireBonus == bonus;
    }

    public int matchCount() {
        return matchCount;
    }

    public boolean requireBonus() {
        return requireBonus;
    }

    public int getPrize() {
        return prize;
    }
}
