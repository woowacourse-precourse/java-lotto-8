package lotto.validation;

public class PurchaseValidator {
    private static final int UNIT_PRICE = 1000;

    public static void validate(String input) {
        int amount;

        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }

        if (amount < UNIT_PRICE) {
            throw new IllegalArgumentException("[ERROR] 로또 1장의 가격은 1,000원 입니다.");
        }

        if (amount % UNIT_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}