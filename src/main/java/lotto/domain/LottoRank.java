package lotto.domain;

public enum LottoRank {
    FIRST(6, "F", 2000000000),
    SECOND(5, "T", 30000000),
    THIRD(5, "F", 1500000),
    FOURTH(4, "F", 50000),
    FIFTH(3, "F", 5000);

    private int matchCount;
    private String bonusMatch;
    private int prizeMoney;

    LottoRank(int matchCount, String bonusMatch, int prizeMoney) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prizeMoney = prizeMoney;
    }
}