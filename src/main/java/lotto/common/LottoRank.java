package lotto.common;

public enum LottoRank {
    FIRST(1, 6, false, 2000000000),
    SECOND(2, 5, true, 30000000),
    THIRD(3, 5, false, 1500000),
    FOURTH(4, 4, false, 50000),
    FIFTH(5, 3, false, 5000),
    MISS(-1, -1, false, 0);

    private final int rank;
    private final int matchingNumberCount;
    private final boolean isBonusNumberMatched;
    private final int winningAmount;

    LottoRank(int rank, int matchingNumberCount, boolean isBonusNumberMatched, int winningAmount) {
        this.rank = rank;
        this.matchingNumberCount = matchingNumberCount;
        this.isBonusNumberMatched = isBonusNumberMatched;
        this.winningAmount = winningAmount;
    }

    public static LottoRank decideRank(int matchingNumberCount, boolean isBonusNumberMatched) {
        for (LottoRank rank : LottoRank.values()) {
            if (rank.matchingNumberCount == matchingNumberCount && rank.isBonusNumberMatched == isBonusNumberMatched) {
                return rank;
            }
        }
        return MISS;
    }

    public int getWinningAmount() {
        return winningAmount;
    }

    public int getRank(){
        return rank;
    }

    public boolean isWinning() {
        return this != MISS;
    }
}
