package data;

public enum LottoResult {
    FIRST_PLACE(6, 0, 2_000_000_000),
    SECOND_PLACE(5, 1, 30_000_000),
    THIRD_PLACE(5, 0, 1_500_000),
    FOURTH_PLACE(4, 0, 50_000),
    FIFTH_PLACE(3, 0, 5_000),
    NO_WIN(0,0,0);


    int matchCount;
    int neededBonusMatchCount;
    int prizeMoney;
    LottoResult(int matchCount, int neededBonusMatchCount, int prizeMoney) {
        this.matchCount= matchCount;
        this.neededBonusMatchCount= neededBonusMatchCount;
        this.prizeMoney= prizeMoney;
    }

    LottoResult getResult(int matchCount, int bonusMatchCount, int prizeMoney) {
        if (matchCount == LottoResult.FIRST_PLACE.matchCount && bonusMatchCount >= LottoResult.FIRST_PLACE.neededBonusMatchCount)
            return FIRST_PLACE;
        if (matchCount == LottoResult.SECOND_PLACE.matchCount && bonusMatchCount >= LottoResult.SECOND_PLACE.neededBonusMatchCount)
            return SECOND_PLACE;
        if (matchCount == LottoResult.THIRD_PLACE.matchCount && bonusMatchCount >= LottoResult.THIRD_PLACE.neededBonusMatchCount)
            return THIRD_PLACE;
        if (matchCount == LottoResult.FOURTH_PLACE.matchCount && bonusMatchCount >= LottoResult.FOURTH_PLACE.neededBonusMatchCount)
            return FOURTH_PLACE;
        if (matchCount == LottoResult.FIFTH_PLACE.matchCount && bonusMatchCount >= LottoResult.FIFTH_PLACE.neededBonusMatchCount)
            return FIFTH_PLACE;

        return NO_WIN;
    }
}
