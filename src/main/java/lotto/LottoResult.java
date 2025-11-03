package lotto;

public enum LottoResult {
    THREE,
    FOUR,
    FIVE,
    FIVE_AND_BONUS,
    SIX;

    public static LottoResult of(long matchCount, boolean matchBonus) {
        if (matchCount == 6) return SIX;
        if (matchCount == 5 && matchBonus) return FIVE_AND_BONUS;
        if (matchCount == 5) return FIVE;
        if (matchCount == 4) return FOUR;
        if (matchCount == 3) return THREE;
        return null;
    }
}
