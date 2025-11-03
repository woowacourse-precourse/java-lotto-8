package lotto;

public enum LottoRank {
    FIFTH(3, 5000),
    FOURTH(4, 50000),
    THIRD(5, 1500000),
    SECOND(5, 30000000),
    FIRST(6, 2000000000);

    LottoRank(int totalCorrectNumbers, int reward) {
        this.totalCorrectNumbers = totalCorrectNumbers;
        this.reward = reward;
    }

    private final int totalCorrectNumbers;
    private final int reward;

    public int getTotalCorrectNumbers() {
        return totalCorrectNumbers;
    }

    public int getReward() {
        return reward;
    }
}
