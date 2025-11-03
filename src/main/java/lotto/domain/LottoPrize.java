package lotto.domain;

public class LottoPrize {
    private static final int PROFIT_RATE_BASE = 100;

    private final int prizeMoney;

    public LottoPrize(int prizeMoney) {
        this.prizeMoney = prizeMoney;
    }

    public double calculateProfit(int purchasePrice) {
        return (double) prizeMoney / purchasePrice * PROFIT_RATE_BASE;
    }
}
