package lotto;

public enum Rank {
    THREE(3, 5000, "3개 일치"),
    FOUR(4, 50000, "4개 일치"),
    FIVE(5, 1500000, "5개 일치"),
    FIVE_BONUS(51, 30000000, "5개 일치, 보너스 볼 일치"),
    SIX(6, 2000000000, "6개 일치"),
    OTHERS(0, 0, "탈락");

    private final int matchCount;
    private final int prize;
    private final String description;
    private int count;

    Rank(int matchCount, int prize, String description) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.description = description;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrize() {
        return prize;
    }

    public String getDescription() {
        return description;
    }

    public int getCount() {
        return count;
    }

    public void addCount() {
        this.count++;
    }

    public int getTotalPrize() {
        return count * prize;
    }

}
