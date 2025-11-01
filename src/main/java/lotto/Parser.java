package lotto;

public class Parser {
    public int parseAmount(String amountInput) {
        try {
            return Integer.parseInt(amountInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }
}
