package lotto.model;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    private final int matchCount;
    private final boolean matchBouns;
    private final int winPirce;

    LottoRank(int matchCount, boolean matchBouns, int winPirce) {
        this.matchCount = matchCount;
        this.matchBouns = matchBouns;
        this.winPirce = winPirce;
    }

    public int getMatchCount() {
        return this.matchCount;
    }

    public boolean isMatchBouns() {
        return this.matchBouns;
    }

    public int getWinPirce() {
        return this.winPirce;
    }

    public static LottoRank valueOf(int matchCount, boolean matchBouns) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && matchBouns == true) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }
}
