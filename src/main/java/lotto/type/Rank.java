package lotto.type;

import java.util.Optional;

public enum Rank {
    FIFTH(3, false, 5_000, "3개 일치 (5,000원)"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원)"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원)"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원)");

    private final int matchCount;
    private final boolean bonusRequired;
    private final long prize;
    private final String label;

    Rank(int matchCount, boolean bonusRequired, long prize, String label) {
        this.matchCount = matchCount;
        this.bonusRequired = bonusRequired;
        this.prize = prize;
        this.label = label;
    }

    public long prize() { return prize; }
    public String label() { return label; }

    public static Optional<Rank> of(int matched, boolean bonusMatched) {
        if (matched < 3) return Optional.empty();
        if (matched == 6) return Optional.of(FIRST);
        if (matched == 5 && bonusMatched) return Optional.of(SECOND);
        if (matched == 5) return Optional.of(THIRD);
        if (matched == 4) return Optional.of(FOURTH);
        return Optional.of(FIFTH);
    }
}
