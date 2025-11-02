package lotto;

public enum Rank {
    First(6, 2_000_000_000),
    Second(5, true, 30_000_000),
    Third(5, false, 1_500_000),
    Fourth(4, 50_000),
    Fifth(3, 5_000);

    private final int matches;
    private final boolean bonusMatch;
    private final int rewardPerWin;

    Rank(int matches, int rewardPerWin) {
        this(matches, false, rewardPerWin);
    }

    Rank(int matches, boolean bonusMatch, int rewardPerWin) {
        this.matches = matches;
        this.bonusMatch = bonusMatch;
        this.rewardPerWin = rewardPerWin;
    }

    public static Rank valueOf(int matches, boolean bonusMatch) {
        for (Rank rank : Rank.values()) {
            if (rank.matches == matches && rank.bonusMatch == bonusMatch) {
                return rank;
            }
        }

        return null;
    }

    // 상금 계산 메서드
    public int calculateReward(int rankCount) {
        return this.rewardPerWin * rankCount;
    }
}
