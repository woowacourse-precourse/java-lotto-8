package lotto;

public enum MatchingCount {
    ZEro(0, false, "0개 일치", 0),
    ONE(1, false, "1개 일치", 0),
    TWO(2, false, "2개 일치", 0),
    THREE(3, false, "3개 일치 (5,000원)", 5000),
    FOUR(4, false, "4개 일치 (50,000원)", 50000),
    FIVE(5, false, "5개 일치 (1,500,000원)", 1500000),
    FIVE_BONUS(5, true, "5개 일치, 보너스 볼 일치 (30,000,000원)", 30000000),
    SIX(6, false, "6개 일치 (2,000,000,000원)", 2000000000);

    private final int matchingCount;
    private final boolean bonus;
    private final String explain;
    private final int winningMoney;

    MatchingCount(int matchingCount, boolean bonus, String explain, int winningMoney) {
        this.matchingCount = matchingCount;
        this.bonus = bonus;
        this.explain = explain;
        this.winningMoney = winningMoney;
    }

    public String getExplain() {
        return explain;
    }

    public int getMatchingCount() {
        return matchingCount;
    }

    public int getWinningMoney() {
        return winningMoney;
    }

    public static MatchingCount from(int count, boolean bonus) {
        if (count == 5 && bonus) return FIVE_BONUS;
        for (MatchingCount matchingCount : values()) {
            if (matchingCount.matchingCount == count) return matchingCount;
        }
        throw new IllegalArgumentException("[ERROR] 해당되는 매칭 숫자가 존재하지 않습니다.");
    }
}
