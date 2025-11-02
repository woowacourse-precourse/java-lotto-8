package lotto.model;

import java.util.Arrays;

public enum Rank {
    FIRST(6, 2000000000, false, "6개 일치 (2,000,000,000원)"),
    SECOND(5, 30000000, true, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, 1500000, false, "5개 일치 (1,500,000원)"),
    FOURTH(4, 50000, false, "4개 일치 (50,000원)"),
    FIFTH(3, 5000, false, "3개 일치 (5,000원)"),
    NONE(0, 0, false, "");

    private final int matchCount;
    private final int prize;
    private final boolean requireBonus;
    private final String message;

    Rank(int matchCount, int prize, boolean requireBonus, String message) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.requireBonus = requireBonus;
        this.message = message;
    }

    public static Rank of(int matchCount, boolean bonusMatch) {
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }

        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> !rank.requireBonus)
                .findFirst()
                .orElse(NONE);
    }

    public int getPrize() {
        return prize;
    }

    public String getMessage() {
        return message;
    }

    public boolean isWinning() {
        return this != NONE;
    }
}
