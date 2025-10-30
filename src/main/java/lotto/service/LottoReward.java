package lotto.service;

import java.text.DecimalFormat;

public enum LottoReward {

    THREE(3, 5000),
    FOUR(4, 50000),
    FIVE(5, 1500000),
    FIVE_WITH_BONUS(5, 30000000),
    SIX(6, 2000000000);

    private final int correctCount;
    private final int profit;
    private final DecimalFormat decimalFormat;
    private String message;


    LottoReward(int correctCount, int profit) {
        this.correctCount = correctCount;
        this.profit = profit;
        this.decimalFormat = new DecimalFormat("###,###");
    }

    /**
     * Enum 상수들이 생성자를 통해 생성된 이후, static 블록이 실행되어 메시지 초기화
     * 보너스 볼 메시지 생성은 Enum 상수 간의 동일성 비교를 요구함
     * 이는 Enum 상수들이 생성자를 통해 생성된 이후에 비교 가능함
     */
    static {
        for (LottoReward reward : values()) {
            reward.message = reward.buildRewardMessage();
        }
    }

    private String buildRewardMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(correctCount).append("개 일치");
        if (this == FIVE_WITH_BONUS)
            sb.append(", 보너스 볼 일치");
        sb.append(" (").append(decimalFormat.format(profit)).append("원)");
        return sb.toString();
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getProfit() {
        return profit;
    }

    public String getMessage() {
        return message;
    }

    public static LottoReward findByCount(int count, boolean isBonusReward) {
        if (count == 6)
            return SIX;
        else if (count == 5 && isBonusReward)
            return FIVE_WITH_BONUS;
        else if (count == 5)
            return FIVE;
        else if (count == 4)
            return FOUR;
        else if (count == 3)
            return THREE;
        return null;
    }

}
