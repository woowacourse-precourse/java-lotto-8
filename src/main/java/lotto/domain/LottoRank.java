package lotto.domain;

public enum LottoRank {
    FIRST(6, false, "6개 일치 (2,000,000,000원)", 2_000_000_000),
    SECOND(5, true, "5개 일치, 보너스 볼 일치 (30,000,000원)", 30_000_000),
    THIRD(5, false, "5개 일치 (1,500,000원)", 1_500_000),
    FOURTH(4, false, "4개 일치 (50,000원)", 50_000),
    FIFTH(3, false, "3개 일치 (5,000원)", 5_000),
    NONE(0, false, "당첨되지 않음", 0);

    private final int matchCount;
    private final boolean bonusMatch;
    private final String message;
    private final int reward;

    LottoRank(int matchCount, boolean bonusMatch, String message, int reward) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.message = message;
        this.reward = reward;
    }

    public String getMessage() {
        return message;
    }

    public int getReward() {
        return reward;
    }

    public static LottoRank of(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return NONE;
    }
}
