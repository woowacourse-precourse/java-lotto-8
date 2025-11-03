package lotto.domain;

public class PurchaseAmount {
    private static final String ERROR_BLANK = "[ERROR] 구입금액은 공백일 수 없습니다.";
    private static final String ERROR_DIGIT = "[ERROR] 구입금액은 숫자(0-9)만으로 이루어져야 합니다.";
    private static final String ERROR_INTEGER_RANGE = "[ERROR] 구입금액은 int 범위 안에서 입력해주세요.";
    private static final String ERROR_POSITIVE = "[ERROR] 구입 금액은 0보다 커야 합니다.";
    private static final String ERROR_DIVIDE = "[ERROR] 구입 금액은 1000으로 나누어 떨어져야합니다.";
    private final int amount;

    private PurchaseAmount(int amount) {
        this.amount = amount;
    }

    public static PurchaseAmount from(String userInput) {
        userInput = userInput.strip();
        validateUserInput(userInput);
        int amount = userInputToInteger(userInput);
        return of(amount);
    }

    public static PurchaseAmount of(int value) {
        validateValue(value);
        return new PurchaseAmount(value);
    }

    private static void validateUserInput(String userInput) {
        validateBlank(userInput);
        validateDigit(userInput);
    }

    private static void validateBlank(String userInput) {
        if (userInput == null || userInput.isBlank()) {
            throw new IllegalArgumentException(ERROR_BLANK);
        }
    }

    private static void validateDigit(String userInput) {
        if (containsNonDigit(userInput)) {
            throw new IllegalArgumentException(ERROR_DIGIT);
        }
    }

    private static int userInputToInteger(String userInput) {
        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INTEGER_RANGE);
        }
    }

    private static boolean containsNonDigit(String userInput) {
        return !userInput.chars()
                .allMatch(ch -> ('0' <= ch) && (ch <= '9'));
    }

    private static void validateValue(int value) {
        validatePositiveNumber(value);
        validateDivisibleByPrice(value);
    }

    private static void validatePositiveNumber(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ERROR_POSITIVE);
        }
    }

    private static void validateDivisibleByPrice(int value) {
        int remainder = value % LottoPolicy.TICKET_PRICE;
        if (remainder != 0) {
            throw new IllegalArgumentException(ERROR_DIVIDE);
        }
    }

    public int calculateQuantity() {
        return amount / LottoPolicy.TICKET_PRICE;
    }

    public int getValue() {
        return amount;
    }
}
