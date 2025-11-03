// src/main/java/lotto/service/PurchaseAmountValidator.java
package lotto.service;

public final class PurchaseAmountValidator {

    private static final int UNIT_PRICE = 1000;

    private PurchaseAmountValidator() {
    }

    public static int validate(final String input) {
        int amount = parseToInt(input);
        validatePositive(amount);
        validateUnit(amount);
        return amount;
    }

    private static int parseToInt(final String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validatePositive(final int amount) {
        if (amount < UNIT_PRICE) {
            throw new IllegalArgumentException("[ERROR] 최소 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }

    private static void validateUnit(final int amount) {
        if (amount % UNIT_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
    public static void validateInt(final int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

}
