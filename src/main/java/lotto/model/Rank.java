package lotto.model;


import static lotto.model.Constants.FIVE;

public enum Rank {
    MATCH_SIX(6, false, 2_000_000_000),
    MATCH_FIVE_AND_BONUS(5, true, 30_000_000),
    MATCH_FIVE(5, false, 1_500_000),
    MATCH_FOUR(4, false, 50_000),
    MATCH_THREE(3, false, 5_000);

    private final int matchCount;
    private final boolean bonus;
    private final int prize;

    Rank(int matchCount, boolean bonus, int prize) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.prize = prize;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isBonus() {
        return bonus;
    }

    public int getPrize() {
        return prize;
    }

    public static Rank findRank(int count, boolean bonus) {
        Rank[] values = Rank.values();

        if (count == FIVE) {
            return findFiveRank(bonus);
        }

        for (Rank value : values) {
            if (value.getMatchCount() == count) {
                return value;
            }
        }

        return null;
    }

    private static Rank findFiveRank(boolean bonus) {
        if (bonus) {
            return Rank.MATCH_FIVE_AND_BONUS;
        }

        return Rank.MATCH_FIVE;
    }
}
