package lotto.model;

import java.util.Arrays;

public enum LottoRank {

    FIRST_PLACE(6, false, 2000000000),
    SECOND_PLACE(5, true, 30000000),
    THIRD_PLACE(5, false, 1500000),
    FOURTH_PLACE(4, false, 50000),
    FIFTH_PLACE(3, false, 5000),
    NO_PRIZE(0, false, 0);


    private final int matchingCount;
    private final boolean hasBonus;
    private final int prize;

    LottoRank(int matchingCount, boolean hasBouns, int prize) {
        this.matchingCount = matchingCount;
        this.hasBonus = hasBouns;
        this.prize = prize;
    }

    public static LottoRank from(int matchingCount, boolean hasBonus) {
        return Arrays.stream(LottoRank.values())
                .filter(rank -> rank.matchingCount == matchingCount
                        && rank.getHasBonus() == hasBonus
                )
                .findFirst()
                .orElse(NO_PRIZE);
    }

    public boolean getHasBonus() {
        return this.hasBonus;
    }

    public int getPrize() {
        return this.prize;
    }

    public String getPrizeToString() {
        return String.format("%,d", this.prize);
    }

    public int getMatchingCount() {
        return this.matchingCount;
    }
}
