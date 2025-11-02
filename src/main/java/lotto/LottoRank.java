package lotto;

enum LottoRank {
    FIRST(6, false, 2_000_000_000L, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000L, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000L, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000L, "3개 일치 (5,000원)"),
    NONE(0, false, 0L, "꽝");

    private final int matchCount;
    private final boolean bonusMatch;
    private final long reward;
    private final String description;

    LottoRank(int matchCount, boolean bonusMatch, long reward, String description) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.reward = reward;
        this.description = description;
    }

    public long getReward() { return reward; }

    public String getDescription() { return description; }

    public int getMatchCount() { return matchCount; }

    public boolean isBonus() { return bonusMatch; }

    public static LottoRank of(long matchCount, boolean bonusMatched) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return NONE;
    }

}
