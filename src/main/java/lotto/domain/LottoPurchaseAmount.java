package lotto.domain;

public class LottoPurchaseAmount {

    private final int amount;

    public LottoPurchaseAmount(final String amount) {
        validatePurchaseAmountNonBlank(amount);
        this.amount = Integer.parseInt(amount);
    }

    private static String validatePurchaseAmountNonBlank(final String amount) {
        if (amount == null || amount.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 비어있거나 공백일 수 없습니다.");
        }
        return amount.strip();
    }

    public int getAmount() {
        return amount;
    }
}
