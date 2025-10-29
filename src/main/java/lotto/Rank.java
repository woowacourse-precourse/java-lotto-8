package lotto;

public enum Rank {
    FIRST(6, 2000000000, false),
    SECOND(5, 30000000, true),
    THIRD(5, 1500000, false),
    FOURTH(4, 50000, false),
    FIFTH(3, 5000, false),
    FAIL(0, 0, false);

    private int match;
    private int money;
    private boolean isBonus;

    Rank(int match, int money, boolean hasBonus) {
        this.match = match;
        this.money = money;
        this.isBonus = hasBonus;
    }

    public int getMatch() {
        return match;
    }

    public int getMoney() {
        return money;
    }

    public boolean hasBonus() {
        return isBonus;
    }
}
