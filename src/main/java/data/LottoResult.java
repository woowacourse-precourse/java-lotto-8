package data;

public enum LottoResult {
    FIRST_PLACE(6, 0, 2_000_000_000),
    SECOND_PLACE(5, 1, 30_000_000),
    THIRD_PLACE(5, 0, 1_500_000),
    FOURTH_PLACE(4, 0, 50_000),
    FIFTH_PLACE(3, 0, 5_000),
    NO_WIN(0, 0, 0);


    private int matchCount;
    private int neededBonusMatchCount;
    private int prizeMoney;

    public int getMatchCount() {
        return this.matchCount;
    }

    public int getNeededBonusMatchCount() {
        return this.neededBonusMatchCount;
    }

    public int getPrizeMoney() {
        return this.prizeMoney;
    }

    LottoResult(int matchCount, int neededBonusMatchCount, int prizeMoney) {
        this.matchCount = matchCount;
        this.neededBonusMatchCount = neededBonusMatchCount;
        this.prizeMoney = prizeMoney;
    }

    public static LottoResult getResult(int matchCount, int bonusMatchCount) {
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
