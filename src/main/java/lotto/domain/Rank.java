package lotto.domain;

public enum Rank {
    FIRST(LottoGameRules.NUMBER_COUNT, 2_000_000_000L),
    MISS(0, 0L);

    private final int matchCount;
    private final long prizeMoney;

    Rank(int matchCount, long prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == LottoGameRules.NUMBER_COUNT) {
            return FIRST;
        }
        return MISS;
    }
}
