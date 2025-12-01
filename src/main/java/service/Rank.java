package service;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000), SECOND(5, true, 30_000_000), THIRD(5, false, 1_500_000), FOURTH(4, false, 50_000), FIFTH(3, false, 5_000), FAIL(0, false, 0);

    private final int match;
    private final boolean bonus;
    private final int money;

    Rank(int match, boolean bonus, int money) {
        this.match = match;
        this.bonus = bonus;
        this.money = money;
    }

    public static Rank of(int matchCount, boolean bonusMatch) {
        return Arrays.stream(values()).filter(rank -> rank.match == matchCount && (rank.bonus == bonusMatch || rank.match != 5)).findFirst().orElse(FAIL);
    }

    public int getMoney() {
        return money;
    }

    public int getMatch() {
        return match;
    }
}