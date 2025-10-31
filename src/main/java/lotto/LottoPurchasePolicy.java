package lotto;

public final class LottoPurchasePolicy {

    private final int lottoPrice;

    public LottoPurchasePolicy(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public final int calculatePurchasableCount(int amount) {
        return amount / this.lottoPrice;
    }
}
