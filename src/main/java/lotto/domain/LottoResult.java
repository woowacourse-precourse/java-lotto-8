package lotto.domain;

import java.util.function.Supplier;

public enum LottoResult {
    FIRST(6, false, () -> 2000000000),
    SECOND(5, true, () -> 30000000),
    THIRD(5, false, () -> 1500000),
    FOURTH(4, false, () -> 50000),
    FIFTH(3, false, () -> 5000),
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