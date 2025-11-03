package lotto.domain;

public class LottoBuyer {

    public LottoBuyer(String purchaseAmount, int lottoPrice) {
        int amount = Integer.parseInt(purchaseAmount);
        if (amount % lottoPrice != 0) {
            throw new IllegalArgumentException();
        }
    }
}
