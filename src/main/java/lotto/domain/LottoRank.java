package lotto.domain;

public enum LottoRank {

    FIRST(6, 2000000000),
    SECOND(5, 30000000),
    THIRD(5, 1500000),
    FOURTH(4, 50000),
    FIFTH(3, 5000),
    MISS(0,0),
    ;

    private final int matchCount;
    private final int prizeMoney;

    LottoRank(int matchCout, int prizeMoney){
        this.matchCount = matchCout;
        this.prizeMoney = prizeMoney;
    }

    public static LottoRank checkRank(int matchCout, boolean hasBonus){
        if (matchCout == 6){
            return FIRST;
        }
        if (matchCout == 5 && hasBonus){
            return SECOND;
        }
        if (matchCout == 5){
            return THIRD;
        }
        if (matchCout == 4){
            return FOURTH;
        }
        if (matchCout == 3){
            return FIFTH;
        }
        return MISS;
    }

    public int getMatchCout() {
        return matchCount;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }
}
