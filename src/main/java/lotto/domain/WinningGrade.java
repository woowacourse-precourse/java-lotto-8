package lotto.domain;

import java.util.Arrays;

public enum WinningGrade {
    FIRST(6, false, 2_000_000_000, "6개 일치"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000, "5개 일치"),
    FOURTH(4, false, 50_000, "4개 일치"),
    FIFTH(3, false, 5_000, "3개 일치"),
    NONE(0, false, 0, "");

    private final int matchCount;
    private final boolean hasBonus;
    private final long prize;
    private final String description;

    WinningGrade(int matchCount, boolean hasBonus, long prize, String description) {
        this.matchCount = matchCount;
        this.hasBonus = hasBonus;
        this.prize = prize;
        this.description = description;
    }

    public static WinningGrade findGrade(int matchCount, boolean hasBonus) {
        return Arrays.stream(values())
            .filter(grade -> matchesGrade(grade, matchCount, hasBonus))
            .findFirst()
            .orElse(NONE);
    }

    private static boolean matchesGrade(WinningGrade grade, int matchCount, boolean hasBonus) {
        return grade.matchCount == matchCount && grade.hasBonus == hasBonus;
    }

    public long getPrize() {
        return this.prize;
    }

    public String getDescription() {
        return this.description;
    }

    public int getMatchCount() {
        return this.matchCount;
    }
}
