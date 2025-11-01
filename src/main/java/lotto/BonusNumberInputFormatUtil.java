package lotto;

public class BonusNumberInputFormatUtil {
    private static final Integer MAX_THRESHOLD = 45;
    private static final Integer MIN_THRESHOLD = 1;

    public static boolean checkValidation(String input) {
        validateNull(input);
        validateType(input);
        return true;
    }

    private static void validateRange(int bonusNumber) {
        if (bonusNumber < MIN_THRESHOLD || bonusNumber > MAX_THRESHOLD) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1 - 45 사잇값 이어야 합니다.");
        }
    }

    private static void validateNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 입력해주세요.");
        }
    }

    private static void validateType(String input) {
        try {
            int bonusNumber = Integer.parseInt(input);
            validateRange(bonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 정수로 입력해주세요.");
        }
    }
}
