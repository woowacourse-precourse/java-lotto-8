package lotto;

public enum LottoRank {

    NONE(0, 0),             //index = -1
    FIFTH(3, 5000),         //index = 0
    FOURTH(4, 50000),       //index = 1
    THIRD(5, 1500000),      //index = 2
    SECOND(5, 30000000),    //index = 3
    FIRST(6, 2000000000);   //index = 4

    private final int matchCount;
    private final int prize;

    LottoRank(int matchCount, int prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    public int getPrize() {
        return prize;
    }

    public static LottoRank from(int matchCount, boolean hasBonus) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && hasBonus) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return NONE;
    }
}
