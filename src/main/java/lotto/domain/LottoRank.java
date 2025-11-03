package lotto.domain;

public enum LottoRank {
    FIRST(1, 6, 0, 2000000000),
    SECOND(2, 5, 1, 30000000),
    THIRD(3, 5, 0, 1500000),
    FOURTH(4, 4, 0, 50000),
    FIFTH(5, 3, 0, 5000),
    FAIL(6, 0, 0, 0);

    private final int rank;
    private final int normalWinningCount;
    private final int bonusWinningCount;
    private final int winningMoney;

    LottoRank(int rank, int normalWinningCount, int bonusWinningCount, int winningMoney) {
        this.rank = rank;
        this.normalWinningCount = normalWinningCount;
        this.bonusWinningCount = bonusWinningCount;
        this.winningMoney = winningMoney;
    }

    public static Integer matchRank(int normalWinningCount, int bonusWinningCount) {
        for (LottoRank rank : LottoRank.values()) {
            if (rank.normalWinningCount == normalWinningCount && rank.bonusWinningCount == bonusWinningCount) {
                return rank.rank;
            }
        }
        return FAIL.rank;
    }

    public static Integer getWinningMoney(int rank) {
        for (LottoRank lottoRank : LottoRank.values()) {
            if (lottoRank.rank == rank) {
                return lottoRank.winningMoney;
            }
        }
        return 0;
    }

    public static LottoRank getLottoRankByRank(int rank) {
        for (LottoRank lottoRank : LottoRank.values()) {
            if (lottoRank.rank == rank) {
                return lottoRank;
            }
        }
        return null;
    }

    public int getNormalWinningCount() {
        return normalWinningCount;
    }

    public int getBonusWinningCount() {
        return bonusWinningCount;
    }

    public int getWinningMoney() {
        return winningMoney;
    }
}

