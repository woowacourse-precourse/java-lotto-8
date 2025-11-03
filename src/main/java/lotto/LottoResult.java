package lotto;

public enum LottoResult {

    FIRST(6, 2_000_000_000, false),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000, false),
    FOURTH(4, 50_000, false),
    FIFTH(3, 5_000, false);

    private final int matchCount;
    private final int prize;
    private final boolean needBonus;

    LottoResult(int matchCount, int prize, boolean needBonus) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.needBonus = needBonus;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrize() {
        return prize;
    }

    public static LottoResult findResult(int matchCount, boolean hasBonus) {
        if (matchCount == 5 && hasBonus) {
            return SECOND;
        }

        for (LottoResult result : values()) {
            if (result.matchCount == matchCount && !result.needBonus) {
                return result;
            }
        }

        return null;
    }
}