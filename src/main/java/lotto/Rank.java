package lotto;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true,   30_000_000L),
    THIRD(5, false,   1_500_000L),
    FOURTH(4, false,     50_000L),
    FIFTH(3, false,      5_000L),
    MISS(0, false,            0L);

    private final int match;
    private final boolean bonusRequired;
    private final long prize;

    Rank(int match, boolean bonusRequired, long prize) {
        this.match = match;
        this.bonusRequired = bonusRequired;
        this.prize = prize;
    }

    public long prize() {
        return prize;
    }

    /**
     * 일치 개수와 보너스 여부로 등수 판정.
     * else/switch 없이 조기 반환으로 구현.
     */
    public static Rank of(int matched, boolean bonusHit) {
        if (matched == 6) return FIRST;
        if (matched == 5 && bonusHit) return SECOND;
        if (matched == 5) return THIRD;
        if (matched == 4) return FOURTH;
        if (matched == 3) return FIFTH;
        return MISS;
    }
}
