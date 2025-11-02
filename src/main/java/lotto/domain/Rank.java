package lotto.domain;

import java.util.Arrays;
import java.util.function.Predicate;

public enum Rank {
    FIRST(6, 2_000_000_000L, "6개 일치"),
    SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치", true),
    THIRD(5, 1_500_000L, "5개 일치", false),
    FOURTH(4, 50_000L, "4개 일치"),
    FIFTH(3, 5_000L, "3개 일치"),
    MISS(0, 0L, "낙첨"); // 0~2개 일치

    private final int matchCount;
    private final long prizeMoney;
    private final String description;
    private final Predicate<Boolean> bonusPredicate; // 보너스 일치 여부 조건

    // 4등, 5등, 1등, MISS (보너스 불필요)
    Rank(int matchCount, long prizeMoney, String description) {
        this(matchCount, prizeMoney, description, bonus -> true);
    }

    // 2등, 3등
    Rank(int matchCount, long prizeMoney, String description, boolean requiresBonus) {
        this(matchCount, prizeMoney, description, hasBonus -> hasBonus == requiresBonus);
    }

    // 마스터 생성자
    Rank(int matchCount, long prizeMoney, String description, Predicate<Boolean> bonusPredicate) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.description = description;
        this.bonusPredicate = bonusPredicate;
    }

    public static Rank valueOf(int matchCount, boolean hasBonus) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> rank.bonusPredicate.test(hasBonus))
                .findFirst()
                .orElse(MISS);
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public String getDescription() {
        return description;
    }
}
