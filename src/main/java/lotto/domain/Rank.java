package lotto.domain;

public enum Rank {
    FIRST(LottoGameRules.NUMBER_COUNT, 2_000_000_000L),
    SECOND(LottoGameRules.NUMBER_COUNT - 1, 30_000_000L),
    THIRD(LottoGameRules.NUMBER_COUNT - 1, 1_500_000L),
    FOURTH(LottoGameRules.NUMBER_COUNT - 2, 50_000L),
    FIFTH(LottoGameRules.NUMBER_COUNT - 3, 5_000L),
    MISS(0, 0L);

    private final int matchCount;
    private final long prizeMoney;

    Rank(int matchCount, long prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount && bonusMatch) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount) {
            return THIRD;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        return MISS;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }
}