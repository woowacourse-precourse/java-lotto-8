package lotto.domain;

import java.util.Arrays;
import java.util.List;

/**
 * 1등: 6개 번호 일치 / 2,000,000,000원 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원 3등: 5개 번호 일치 / 1,500,000원 4등:
 * 4개 번호 일치 / 50,000원 5등: 3개 번호 일치 / 5,000원
 */
public enum Prize {
    FIRST(6, false, 2_000_000_000, "6개 일치"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000, "5개 일치"),
    FOURTH(4, false, 50_000, "4개 일치"),
    FIFTH(3, false, 5_000, "3개 일치"),
    NONE(0, false, 0, "")
    ;

    private final int matchCount;
    private final boolean matchBonus;
    private final int prizeAmount;
    private final String description;

    Prize(int matchCount, boolean matchBonus, int prizeAmount, String description) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prizeAmount = prizeAmount;
        this.description = description;
    }

    public static Prize valueOf(int matchCount, boolean matchBonus) {
        return Arrays.stream(values())
                     .filter(prize -> prize.matchCount == matchCount)
                     .filter(prize -> prize.matchBonus == matchBonus)
                     .findFirst()
                     .orElse(NONE);
    }

    public static List<Prize> getDisplayOrder() {
        return List.of(FIFTH, FOURTH, THIRD, SECOND, FIRST);
    }

    public String getDescription() {
        return description;
    }

    public int getPrizeAmount() {
        return prizeAmount;
    }

    public boolean isWinning() {
        return this != NONE;
    }
}
