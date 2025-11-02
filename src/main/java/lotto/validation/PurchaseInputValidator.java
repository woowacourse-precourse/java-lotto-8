package lotto.validation;

public class PurchaseInputValidator {
    private static final int UNIT = 1_000;

    private PurchaseInputValidator() {
    }

    public static void validate(String purchaseInput) {
        validateNotNull(purchaseInput);
        validateNotBlank(purchaseInput);
        validateDigitsOnly(purchaseInput);
        validateMinimumAmount(purchaseInput);
        validateAmountByUnit(purchaseInput);
    }

    private static void validateNotNull(String purchaseInput) {
        if (purchaseInput == null) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateNotBlank(String purchaseInput) {
        if (purchaseInput.isBlank()) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateDigitsOnly(String purchaseInput) {
        if (!purchaseInput.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateMinimumAmount(String purchaseInput) {
        if (Integer.parseInt(purchaseInput) < UNIT) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateAmountByUnit(String purchaseInput) {
        if ((Integer.parseInt(purchaseInput) % UNIT) != 0) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }
}
