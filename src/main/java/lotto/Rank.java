package lotto;

public enum Rank {
    // 3개 일치부터 6개 일치까지 순서대로 정의
    FIFTH(5_000, "3개 일치 (5,000원)"),
    FOURTH(50_000, "4개 일치 (50,000원)"),
    THIRD(1_500_000, "5개 일치 (1,500,000원)"),
    SECOND(30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    FIRST(2_000_000_000, "6개 일치 (2,000,000,000원)"),
    ZERO(0, "");

    private final int prizeMoney;
    private final String message;

    Rank(int prizeMoney, String message) {
        this.prizeMoney = prizeMoney;
        this.message = message;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public String getMessage() {
        return message;
    }

    public static Rank determineRank(int matchRank, boolean bonusRank) {
        if (matchRank == 6)
            return FIRST;
        if (matchRank == 5 && bonusRank)
            return SECOND;
        if (matchRank == 5)
            return THIRD;
        if (matchRank == 4)
            return FOURTH;
        if (matchRank == 3)
            return FIFTH;
        return ZERO;
    }
}