package lotto.domain;

public class Profit {
    private final double rate;

    private Profit(double rate) {
        this.rate = Math.round(rate * 10) / 10.0;
    }

    public static Profit of(long totalPrize, int purchaseAmount) {
        double rate = (double) totalPrize / purchaseAmount * 100;
        return new Profit(rate);
    }

    public double getRate() {
        return rate;
    }
}