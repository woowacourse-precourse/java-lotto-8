package lotto.domain;

import java.math.BigDecimal;

public enum Rank {

    FIRST(6, false, BigDecimal.valueOf(2_000_000_000L), "6개 일치"),
    SECOND(5, true, BigDecimal.valueOf(30_000_000L), "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, BigDecimal.valueOf(1_500_000L), "5개 일치"),
    FOURTH(4, false, BigDecimal.valueOf(50_000L), "4개 일치"),
    FIFTH(3, false, BigDecimal.valueOf(5_000L), "3개 일치"),
    MISS(0, false, BigDecimal.valueOf(0L), "");

    private final int matchCount;
    private final boolean needBonusMatch;
    private final BigDecimal prize;
    private final String resultComment;

    Rank(int matchCount, boolean needBonusMatch, BigDecimal prize, String resultComment) {
        this.matchCount = matchCount;
        this.needBonusMatch = needBonusMatch;
        this.prize = prize;
        this.resultComment = resultComment;

    }

    public int getMatchCount() {
        return matchCount;
    }

    public BigDecimal getPrize() {
        return prize;
    }

    public String getResultComment() {
        return resultComment;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return MISS;
    }
}
