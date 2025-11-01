package lotto.domain;

import java.util.function.Supplier;

public enum LottoResult {
    FIRST(6, false, () -> LottoConfig.FIRST_PRIZE),
    SECOND(5, true, () -> LottoConfig.SECOND_PRIZE),
    THIRD(5, false, () -> LottoConfig.THIRD_PRIZE),
    FOURTH(4, false, () -> LottoConfig.FOURTH_PRIZE),
    FIFTH(3, false, () -> LottoConfig.FIFTH_PRIZE),
    ETC(-1, false, () -> 0);

    private final int matches;
    private final boolean hasBonus;
    private final Supplier<Integer> prize;

    LottoResult(int matches, boolean hasBonus, Supplier<Integer> prize) {
        this.matches = matches;
        this.hasBonus = hasBonus;
        this.prize = prize;
    }

    public int getMatches() {
        return matches;
    }

    public boolean getHasBonus() {
        return hasBonus;
    }

    public int getPrize() {
        return prize.get();
    }

    public static LottoResult findGrade(int matches, boolean hasBonus) {
        if (matches == 6) {
            return FIRST;
        }
        if (matches == 5 && hasBonus) {
            return SECOND;
        }
        if (matches == 5) {
            return THIRD;
        }
        if (matches == 4) {
            return FOURTH;
        }
        if (matches == 3) {
            return FIFTH;
        }
        return ETC;
    }
}