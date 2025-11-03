package lotto.exception;

public class Validator {
    // 로또 구입 금액 검증
    public void validatePurchasePrice(String input) {
        isNullOrEmpty(input); // 1. 입력한 값이 null이거나 빈 문자열인지 확인
        isNumeric(input); // 2. 입력한 값이 숫자인지 확인
        isThousandUnitPositive(input); // 3. 입력한 값이 1000원 단위의 양수인지 확인
    }

    // ================== 로또 구입 금액 검증 메서드 [S] ==================
    // 입력 값이 null이거나 빈 문자열인지 확인
    private void isNullOrEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해주세요.");
        }
    }

    // 입력 값이 숫자인지 확인
    private void isNumeric(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    // 입력 값이 1000원 단위의 양수인지 확인
    private void isThousandUnitPositive(String input) {
        int amount = Integer.parseInt(input);
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }
    // ================== 로또 구입 금액 검증 메서드 [E] ==================
}
