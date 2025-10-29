package lotto.domain;

public class LottoOrder {
    private static final Integer LOTTO_PRICE = 1000;

    private final Integer purchaseAmount;

    public LottoOrder(Integer purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    private void validate(Integer purchaseAmount) {
        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원으로 나누어 떨어져야 합니다.");
        }
    }
}
