package lotto.model;

public enum PrizeEnum {
    FOURTH_PRIZE(5_000),
    THIRD_PRIZE(5_0000),
    SECOND_PRIZE(1_500_000),
    SECOND_BONUS_PRIZE(30_000_000),
    FIRST_PRIZE(2_000_000_000),
    MISS(0);

    private final Integer prize;

    PrizeEnum(Integer prize){
        this.prize = prize;
    }

    public Integer getPrize(){
        return prize;
    }

    public static PrizeEnum findRank(int matchCount, boolean bonusMatch){
        if (matchCount == 6) return FIRST_PRIZE;
        if (matchCount == 5 && bonusMatch) return SECOND_BONUS_PRIZE;
        if (matchCount == 5) return SECOND_PRIZE;
        if (matchCount == 4) return THIRD_PRIZE;
        if (matchCount == 3) return FOURTH_PRIZE;
        return MISS;
    }

}
