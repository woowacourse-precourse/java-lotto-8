package lotto.domain;

public enum Rank {
    FIRST(6, 2_000_000_000L, "6개 일치 (2,000,000,000원)"),
    SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, 1_500_000L, "5개 일치 (1,500,000원)"),
    FOURTH(4, 50_000L, "4개 일치 (50,000원)"),
    FIFTH(3, 5_000L, "3개 일치 (5,000원)"),
    NONE(0, 0L, "-");

    private final int match;
    private final long prize;
    private final String label;

    Rank(int match, long prize, String label) {
        this.match = match;
        this.prize = prize;
        this.label = label;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatched) {
        if (matchCount == FIRST.match) {
            return FIRST;
        }
        if (matchCount == SECOND.match && bonusMatched) {
            return SECOND;
        }
        if (matchCount == THIRD.match) {
            return THIRD;
        }
        if (matchCount == FOURTH.match) {
            return FOURTH;
        }
        if (matchCount == FIFTH.match) {
            return FIFTH;
        }
        return NONE;
    }

    public long getPrize() {
        return prize;
    }

    public String getLabel() {
        return label;
    }

}
