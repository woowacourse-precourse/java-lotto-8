package lotto.domain;

import java.util.Arrays;
import java.util.List;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private static final String MESSAGE_FIRST = "6개 일치 (2,000,000,000원)";
    private static final String MESSAGE_SECOND = "5개 일치, 보너스 볼 일치 (30,000,000원)";
    private static final String MESSAGE_THIRD = "5개 일치 (1,500,000원)";
    private static final String MESSAGE_FOURTH = "4개 일치 (50,000원)";
    private static final String MESSAGE_FIFTH = "3개 일치 (5,000원)";
    private static final String MESSAGE_NONE = "";

    private final int count;
    private final boolean bonus;
    private final int prize;

    Rank(int count, boolean bonus, int prize) {
        this.count = count;
        this.bonus = bonus;
        this.prize = prize;
    }

    public static Rank of(int count, boolean bonusMatched) {
        if (count == 6) {
            return FIRST;
        }
        if (count == 5 && bonusMatched) {
            return SECOND;
        }
        if (count == 5) {
            return THIRD;
        }
        if (count == 4) {
            return FOURTH;
        }
        if (count == 3) {
            return FIFTH;
        }
        return NONE;
    }

    public int getPrize() {
        return prize;
    }

    public String getMessage() {
        if (this == FIRST) {
            return MESSAGE_FIRST;
        }
        if (this == SECOND) {
            return MESSAGE_SECOND;
        }
        if (this == THIRD) {
            return MESSAGE_THIRD;
        }
        if (this == FOURTH) {
            return MESSAGE_FOURTH;
        }
        if (this == FIFTH) {
            return MESSAGE_FIFTH;
        }
        return MESSAGE_NONE;
    }

    public static List<Rank> viewOrder() {
        return Arrays.asList(FIFTH, FOURTH, THIRD, SECOND, FIRST);
    }

}
