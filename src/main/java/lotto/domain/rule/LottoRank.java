package lotto.domain.rule;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean bonusRequired;
    private final long prize;

    LottoRank(int matchCount, boolean bonusRequired, long prize) {
        this.matchCount = matchCount;
        this.bonusRequired = bonusRequired;
        this.prize = prize;
    }

    public int matchCount() {
        return matchCount;
    }

    public long prize() {
        return prize;
    }

    public static LottoRank valueOf(int matchCount, boolean bonusMatched) {
        for (LottoRank rank : values()) {
            if (isMatch(rank, matchCount, bonusMatched)) {
                return rank;
            }
        }

        return MISS;
    }

    private static boolean isMatch(LottoRank rank, int matchCount, boolean bonusMatched) {
        if (rank.matchCount != matchCount) {
            return false;
        }

        if (!rank.bonusRequired) {
            return true;
        }

        return bonusMatched;
    }
}
