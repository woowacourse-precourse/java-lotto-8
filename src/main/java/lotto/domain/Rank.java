package lotto.domain;

public enum Rank {
    RANK1(6, false, 2000000000L),
    RANK2(5, true, 30000000L),
    RANK3(4, false, 1500000L),
    RANK4(4, false, 50000L),
    RANK5(3, false, 5000L),
    MISS(0, false, 0L);

    public final int match;
    public final boolean bonusFlag;
    public final long prize;

    Rank(int match, boolean bonusFlag, long prize) {
        this.match = match;
        this.bonusFlag = bonusFlag;
        this.prize = prize;
    }

    public static Rank of(int match, boolean bonusFlag) {
        if (match == 6) return RANK1;
        if (match == 5 && bonusFlag) return RANK2;
        if (match == 5) return RANK3;
        if (match == 4) return RANK4;
        if (match == 3) return RANK5;
        return MISS;
    }
}
