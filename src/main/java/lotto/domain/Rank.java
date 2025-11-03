// lotto/domain/Rank.java
package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true,   30_000_000),
    THIRD(5, false,    1_500_000),
    FOURTH(4, false,       50_000),
    FIFTH(3, false,        5_000),
    NONE(0, false,              0);

    public final int prize;
    private final int match;
    private final boolean bonus;

    Rank(int match, boolean bonus, int prize) {
        this.match = match; this.bonus = bonus; this.prize = prize;
    }
    public static Rank of(int m, boolean b) {
        if (m == 6) return FIRST;
        if (m == 5 && b) return SECOND;
        if (m == 5) return THIRD;
        if (m == 4) return FOURTH;
        if (m == 3) return FIFTH;
        return NONE;
    }
}
