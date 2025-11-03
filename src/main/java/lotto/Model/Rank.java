package lotto.Model;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean bonusMatch;
    private final long prize;

    Rank(int matchCount, boolean bonusMatch, long prize){
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
    }

    public long getPrize(){
        return prize;
    }

    public static Rank from(int matchCount, boolean bonusMatch){
        if (matchCount == 6){
            return FIRST;
        }
        if (matchCount == 5 && bonusMatch){
            return SECOND;
        }
        if (matchCount == 4){
            return THIRD;
        }
        if (matchCount == 3){
            return FOURTH;
        }
        return MISS;
    }

}
