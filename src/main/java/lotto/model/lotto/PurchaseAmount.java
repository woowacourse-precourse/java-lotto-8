package lotto.model.lotto;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;

    public int decidePurchaseAmount(int price) {
        validatePriceUnit(price);
        int lottoCount = price / LOTTO_PRICE;
        validatePositiveAmount(lottoCount);
        return lottoCount;
    }

    private void validatePriceUnit(int price) {
        if (price % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 1000원 단위로 입력해 주세요.");
        }
    }

    private void validatePositiveAmount(int lottoCount) {
        if (lottoCount <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 수량은 양수여야 합니다.");
        }
    }
}
