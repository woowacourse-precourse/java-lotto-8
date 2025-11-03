package lotto.view;

/**
 * [기능 목록 1-1]
 * 로또 구입 금액 입력 검증: 숫자 여부, 1000원 단위 검증
 */
public class InputValidator {

    private InputValidator() {}

    // 문자열이 숫자로만 이루어졌는지 검증
    public static int validatePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validatePositive(amount);
        validateUnit(amount);
        return amount;
    }

    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 0보다 커야 합니다.");
        }
    }

    private static void validateUnit(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 단위여야 합니다.");
        }
    }
}
