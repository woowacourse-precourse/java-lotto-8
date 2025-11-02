package lotto.domain;

public class LottoPrize {
    private final int prizeMoney;

    public LottoPrize(int prizeMoney) {
        this.prizeMoney = prizeMoney;
    }

    public double calculateProfit(int purchasePrice) {
        return (double) prizeMoney / purchasePrice * 100;
    }
}
