package lotto;

public enum LottoResult {
    THREE(5_000L),
    FOUR(50_000L),
    FIVE(1_500_000L),
    FIVE_AND_BONUS(30_000_000L),
    SIX(2_000_000_000L);

    private final long prize;

    LottoResult(long prize) {
        this.prize = prize;
    }

    public long getPrize() {
        return prize;
    }

    public static LottoResult of(long matchCount, boolean matchBonus) {
        if (matchCount == 6) return SIX;
        if (matchCount == 5 && matchBonus) return FIVE_AND_BONUS;
        if (matchCount == 5) return FIVE;
        if (matchCount == 4) return FOUR;
        if (matchCount == 3) return THREE;
        return null;
    }
}
