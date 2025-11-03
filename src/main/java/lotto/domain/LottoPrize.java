package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;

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

    /**
     * 조건에 맞는 LottoPrize 중 가장 당첨금이 큰 LottoPrize 찾아서 반환
     * @param correct 당첨 번호 맞힌 개수
     * @param isBonus 보너스 번호 맞췄는지
     * @return 당첨 조건에 맞는 LottoPrize 반환. 순위 외: NONE 반환
     */
    public static LottoPrize getPrize(int correct, boolean isBonus) {
        return Arrays.stream(values())
                .filter(p -> p.requiredMatchCount == correct)     // 맞춘 개수가 동일한 경우만 통과
                .filter(p -> !(p.needBonus && !isBonus))    // needBonus면 isBonus가 true여야 통과
                .max(Comparator.comparingLong((LottoPrize p) -> p.reward))
                .orElse(NONE);
    }

    public LottoPrizeResult result() {
        return new LottoPrizeResult(requiredMatchCount, needBonus, reward, winningCount);
    }

    public void countUp() {
        this.winningCount++;
    }

    public int getWinningCount() {
        return winningCount;
    }

    public static long totalReward() {
        return Arrays.stream(values())
                .mapToLong(prize -> prize.reward * prize.winningCount)
                .sum();
    }
}
