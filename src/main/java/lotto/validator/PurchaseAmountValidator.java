package lotto.validator;

public class PurchaseAmountValidator {
    private static final int LOTTO_PRICE = 1000;

    public static void validate(String input) {
        validateNotEmpty(input);
        validateNumber(input);
        int amount = Integer.parseInt(input);
        validateForm(amount);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.trim().isBlank()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        }
    }

    private static void validateNumber(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validateForm(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
