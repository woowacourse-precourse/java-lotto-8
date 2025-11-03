package lotto.domain;

public enum Rank {
    MISS(0, 0),        // 낙첨
    FIFTH(3, 5_000),   // 3개
    FOURTH(4, 50_000), // 4개
    THIRD(5, 1_500_000), // 5개
    SECOND(5, 30_000_000), // 5개 + 보너스
    FIRST(6, 2_000_000_000); // 6개

    private final int matchCount;
//    private final boolean bonusMatch;
    private final int prize;

    Rank(int matchCount, int prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    public int getPrize() {
        return prize;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public static Rank of(int matchCount, boolean bonus) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonus) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }



}
