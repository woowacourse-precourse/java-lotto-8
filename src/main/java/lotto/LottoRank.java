package lotto;

public enum LottoRank {
    MATCH_1(6, false, 2_000_000_000),
    MATCH_2_BONUS(5, true, 30_000_000),
    MATCH_2(5, false, 1_500_000),
    MATCH_3(4, false, 50_000),
    MATCH_4(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean matchBonus;
    private final int reward;

    LottoRank(int matchCount, boolean matchBonus, int reward) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.reward = reward;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isMatchBonus() {
        return matchBonus;
    }

    public int getReward() {
        return reward;
    }

    public static LottoRank findByRank(int matchCount, boolean matchBonus){
        for(LottoRank rank : values()){
            if(rank.matchCount == matchCount && rank.matchBonus == matchBonus){
                return rank;
            }
        }

        return NONE;
    }
}
