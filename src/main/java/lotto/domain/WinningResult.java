package lotto.domain;

public enum WinningResult {
    THREE(3, false, "5,000", 5_000),
    FOUR(4, false, "50,000", 50_000),
    FIVE(5, false, "1,500,000", 1_500_000),
    FIVE_BONUS(5, true, "30,000,000", 30_000_000),
    SIX(6, false, "2,000,000,000", 2_000_000_000),
    MISS(0, false, "", 0);

    private final int matchCount;
    private final boolean bonusMatch;
    private final String pricePrint;
    private final int price;

    WinningResult(int matchCount, boolean bonusMatch, String pricePrint, int price){
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.pricePrint = pricePrint;
        this.price = price;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isBonusMatch() {
        return bonusMatch;
    }

    public int getPrice() {
        return price;
    }

    public String getPricePrint(){
        return pricePrint;
    }

    public static WinningResult from(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) return SIX;
        if (matchCount == 5 && bonusMatch) return FIVE_BONUS;
        if (matchCount == 5) return FIVE;
        if (matchCount == 4) return FOUR;
        if (matchCount == 3) return THREE;
        return MISS;
    }

    public String getDescription() {
        if (this == MISS) {
            return "";
        }
        if (bonusMatch) {
            return matchCount + "개 일치, 보너스 볼 일치 (" + pricePrint + "원)";
        }
        return matchCount + "개 일치 (" + pricePrint + "원)";
    }

    public static WinningResult[] statisticsOrder() {
        return new WinningResult[]{THREE, FOUR, FIVE, FIVE_BONUS, SIX};
    }
}
