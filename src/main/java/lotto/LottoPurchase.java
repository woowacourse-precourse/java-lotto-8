package lotto;

public class LottoPurchase {

    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_PREFIX = "[ERROR] ";

    public int calculateLottoCount(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        return purchaseAmount / LOTTO_PRICE;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        // 구입 금액이 양수인지 확인
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 양수여야 합니다.");
        }

        // 구입 금액이 1000원 단위인지 확인
        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 " + LOTTO_PRICE + "원 단위로 입력해야 합니다.");
        }
    }
}