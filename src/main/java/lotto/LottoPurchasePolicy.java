package lotto;

public final class LottoPurchasePolicy {

    private final int lottoPrice;

    public LottoPurchasePolicy(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public int calculatePurchasableCount(int amount) {
        validateAmount(amount);
        return calcPurchasableCount(amount);
    }

    private void validateAmount(int amount) {
        if(amount % lottoPrice != 0) {
            throw new IllegalArgumentException("Amount must be a multiple of lottoPrice : " + amount);
        }
    }

    private int calcPurchasableCount(int amount) {
        return amount / this.lottoPrice;
    }
}
