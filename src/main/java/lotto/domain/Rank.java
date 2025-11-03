package lotto.domain;

public enum Rank {

    MISS(0, 0L, "0개 일치 (0원) - "),
    THREE(3, 5_000L, "3개 일치 (5,000원) - "),
    FOUR(4, 50_000L, "4개 일치 (50,000원) - "),
    FIVE(5, 1_500_000L, "5개 일치 (1,500,000원) - "),
    FIVE_BONUS(5, 30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원) - "),
    SIX(6, 2_000_000_000L, "6개 일치 (2,000,000,000원) - ");

    private final Integer matchCount;
    private final Long prizeMoney;
    private final String value;

    Rank(Integer matchCount, Long prizeMoney, String value) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.value = value;
    }

    public static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == SIX.matchCount) {
            return SIX;
        }

        if (matchCount == FIVE.matchCount) {
            return findRankForFiveMatches(hasBonus);
        }

        if (matchCount == FOUR.matchCount) {
            return FOUR;
        }

        if (matchCount == THREE.matchCount) {
            return THREE;
        }

        return MISS;
    }

    private static Rank findRankForFiveMatches(boolean hasBonus) {
        if (hasBonus) {
            return FIVE_BONUS;
        }
        return FIVE;
    }

    public String getValue() {
        return value;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

}
