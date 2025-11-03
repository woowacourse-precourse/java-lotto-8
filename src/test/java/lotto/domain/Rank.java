package lotto.domain;

public enum Rank {
    FIFTH(3, 5000, "3개 일치 (5,000원) - %d개\n"),
    FOURTH(4, 50000, "4개 일치 (50,000원) - %d개\n"),
    THIRD(5, 1500000, "5개 일치 (1,500,000원) - %d개\n"),
    SECOND(5, 30000000, "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n"),
    FIRST(6, 2000000000, "6개 일치 (2,000,000,000원) - %d개\n"),
    ;

    private final int matchCount;
    private final int prizeMoney;
    private final String winningDetails;

    Rank(int matchCount, int prizeMoney, String winningDetails) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.winningDetails = winningDetails;
    }

    public static Rank of(int matchCount, boolean isBonusNumberMatched) {
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == THIRD.matchCount && !isBonusNumberMatched) {
            return THIRD;
        }
        if (matchCount == SECOND.matchCount && isBonusNumberMatched) {
            return SECOND;
        }
        return FIRST;
    }
}
