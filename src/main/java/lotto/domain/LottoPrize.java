package lotto.domain;

public enum LottoPrize {

    FIRST_PRIZE(6, false, 2_000_000_000),
    SECOND_PRIZE(5, true, 30_000_000),
    THIRD_PRIZE(5, false, 1_500_000),
    FOURTH_PRIZE(4, false, 50_000),
    FIFTH_PRIZE(3, false, 5_000),
    NONE(0, false, 0);

    private final int requiredMatchCount;
    private final boolean needBonus;
    private final long reward;

    LottoPrize(int requiredMatchCount, boolean needBonus, int reward) {
        this.requiredMatchCount = requiredMatchCount;
        this.needBonus = needBonus;
        this.reward = reward;
    }

    public static LottoPrize decide(int correct, boolean isBonus) {
        if (correct == FIRST_PRIZE.requiredMatchCount) {
            return FIRST_PRIZE;
        }
        if (correct == SECOND_PRIZE.requiredMatchCount && isBonus) {
            return SECOND_PRIZE;
        }
        if (correct == THIRD_PRIZE.requiredMatchCount) {
            return THIRD_PRIZE;
        }
        if (correct == FOURTH_PRIZE.requiredMatchCount) {
            return FOURTH_PRIZE;
        }
        if (correct == FIFTH_PRIZE.requiredMatchCount) {
            return FIFTH_PRIZE;
        }
        return NONE;
    }

    public long calculateReward(int count) {
        return this.reward * count;
    }

    public int getRequiredMatchCount() {
        return requiredMatchCount;
    }

    public boolean isNeedBonus() {
        return needBonus;
    }

    public long getReward() {
        return reward;
    }
}
