package lotto.Validate;

public class PurchaseAmount {
    private PurchaseAmount() {}

    public static int validate(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }

        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 비어있을 수 없습니다.");
        }

        if (Integer.parseInt(input) % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }

        return Integer.parseInt(input) / 1000;
    }
}


