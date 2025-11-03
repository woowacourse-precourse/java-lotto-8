package lotto.domain;

import java.util.Arrays;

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
    private int winningCount;

    LottoPrize(int requiredMatchCount, boolean needBonus, int reward) {
        this.requiredMatchCount = requiredMatchCount;
        this.needBonus = needBonus;
        this.reward = reward;
        this.winningCount = 0;
    }


    public static void decide(int correct, boolean isBonus) {
        if(correct == FIRST_PRIZE.requiredMatchCount) {
            FIRST_PRIZE.winningCount++;
            return;
        }
        if (correct == SECOND_PRIZE.requiredMatchCount && isBonus) {
            SECOND_PRIZE.winningCount++;
            return;
        }
        if(correct == THIRD_PRIZE.requiredMatchCount) {
            THIRD_PRIZE.winningCount++;
            return;
        }
        if(correct == FOURTH_PRIZE.requiredMatchCount) {
            FOURTH_PRIZE.winningCount++;
            return;
        }
        if(correct == FIFTH_PRIZE.requiredMatchCount) {
            FIFTH_PRIZE.winningCount++;
            return;
        }
        NONE.winningCount++;
    }

    public LottoPrizeResult result() {
        return new LottoPrizeResult(requiredMatchCount, needBonus, reward, winningCount);
    }

    public static long totalReward() {
        return Arrays.stream(values())
                .mapToLong(prize -> prize.reward * prize.winningCount)
                .sum();
    }
}
