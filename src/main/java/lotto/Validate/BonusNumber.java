package lotto.Validate;

public class BonusNumber {
    private BonusNumber() {}

    public static int validate(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }

        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 비어있을 수 없습니다.");
        }

        int value = Integer.parseInt(input);
        if (value < 1 || value > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }

        return value;
    }
}


