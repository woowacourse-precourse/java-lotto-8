package lotto.view;

public class InputValidator {

    private static final String ERROR_PREFIX = "[ERROR] ";

    public boolean valMoney(String target) {
        if (target == null || target.isBlank()) {
            printError("입력값이 비어 있습니다.");
            return false;
        }

        int money;
        try {
            money = Integer.parseInt(target);
        } catch (NumberFormatException e) {
            printError("유효하지 않은 숫자 형식입니다.");
            return false;
        }

        if (money <= 0) {
            printError("구입 금액은 0보다 커야 합니다.");
            return false;
        }

        if (money % 1000 != 0) {
            printError("구입 금액은 1000원 단위여야 합니다.");
            return false;
        }

        return true;
    }

    private void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}
