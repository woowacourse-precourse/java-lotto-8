package lotto.support;

public class Validator {
    private Validator() {}

    public static void validatePurchase(int purchase) {
        if (purchase < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상의 정수여야 합니다.");
        }
        if (purchase % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
