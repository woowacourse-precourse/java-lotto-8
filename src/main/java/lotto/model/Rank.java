package lotto.model;

/**
 * 당첨 등수와 상금을 보관한다.
 */
public enum Rank {

    FIRST(2_000_000_000),
    SECOND(30_000_000),
    THIRD(1_500_000),
    FOURTH(50_000),
    FIFTH(5_000);


    private final int reward;

    Rank(int reward) {
        this.reward = reward;
    }

    public int getReward() {
        return reward;
    }

    public static Rank valueOf(int reward) {
        if (reward == FIRST.reward) {
            return FIRST;
        }
        if (reward == SECOND.reward) {
            return SECOND;
        }
        if (reward == THIRD.reward) {
            return THIRD;
        }
        if (reward == FOURTH.reward) {
            return FOURTH;
        }
        if (reward == FIFTH.reward) {
            return FIFTH;
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상금입니다.");
    }
}
