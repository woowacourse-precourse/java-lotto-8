package lotto.domain;

public class LottoBuyer {

    public LottoBuyer(String purchaseAmount, int lottoPrice) {
        int amount = validateAndParseAmount(purchaseAmount);
        validatePositiveAmount(amount);
        validateAmountUnit(amount, lottoPrice);
    }

    private void validatePositiveAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
    }

    private int validateAndParseAmount(String purchaseAmount) {
        try {
            return Integer.parseInt(purchaseAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmountUnit(int amount, int lottoPrice) {
        if (amount % lottoPrice != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
