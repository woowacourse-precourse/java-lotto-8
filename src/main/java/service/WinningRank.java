package service;

import java.util.Optional;

public enum WinningRank {


    THREE_MATCH(3,5000, "3개 일치 (5,000원) - ", false),
    FOUR_MATCH(4,50000,"4개 일치 (50,000원) - ", false),
    FIVE_MATCH(5,1500000, "5개 일치 (1,500,000원) - ", false),
    FIVE_BONUS_MATCH(5,30000000, "5개 일치, 보너스 볼 일치 (30,000,000원) - ", true),
    SIX_MATCH(6,2000000000, "6개 일치 (2,000,000,000원) - ", false);

    private final int price;
    private final int matchCount;
    private final String message;
    private final boolean bonus;

    WinningRank(int matchCount, int price, String message, boolean bonus) {
        this.matchCount = matchCount;
        this.price = price;
        this.message = message;
        this.bonus = bonus;
    }


    public Optional<WinningRank> findWinningRank(int matchCount, boolean bonus) {

        for (WinningRank value : this.values()) {
            if (value.getMatchCount() == matchCount && value.getBonus() == bonus) {
                return Optional.of(value);
            }
        }
        return Optional.ofNullable(null);
    }

    public int getPrice() {
        return price;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public String getMessage() {
        return message;
    }

    public boolean getBonus() {
        return bonus;
    }
}
