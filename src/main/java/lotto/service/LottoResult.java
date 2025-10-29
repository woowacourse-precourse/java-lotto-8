package lotto.service;

public enum LottoResult {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchedAmount;
    private final boolean isBonusMatched;
    private final int reward;

    LottoResult(int matchedAmount, boolean isBonusMatched, int reward) {
        this.matchedAmount = matchedAmount;
        this.isBonusMatched = isBonusMatched;
        this.reward = reward;
    }

    public int getMatchedAmount() {
        return matchedAmount;
    }

    public boolean getBonusMatched() {
        return isBonusMatched;
    }

    public int getReward() {
        return reward;
    }

    public static LottoResult of(int matchedAmount, boolean isBonusMatched) {
        if (matchedAmount == 6) return FIRST;
        if (matchedAmount == 5 && isBonusMatched == true) return SECOND;
        if (matchedAmount == 5) return THIRD;
        if (matchedAmount == 4) return FOURTH;
        if (matchedAmount == 3) return FIFTH;
        return NONE;
    }
}
