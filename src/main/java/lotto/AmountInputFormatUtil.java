package lotto;

public class AmountInputFormatUtil {
    public static final int DIVIDE_SCALE_POINT = 1000;

    public static boolean checkValidation(String input) {
        validateNull(input);
        validateType(input);
        validateAmountFormat(Integer.parseInt(input));
        validateAmountMinimum(Integer.parseInt(input));
        return true;
    }

    private static void validateNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액을 입력해주세요.");
        }
    }

    private static void validateType(String input) {
        try {
            Integer.valueOf(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액을 정수로 입력해주세요.");
        }
    }

    private static void validateAmountFormat(int amount) {
        if (amount % DIVIDE_SCALE_POINT != 0) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액은 1000원 단위로 나누어 떨어져야합니다.");
        }
    }

    private static void validateAmountMinimum(int amount) {
        if (amount < DIVIDE_SCALE_POINT) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액은 1000원 이상이어야 합니다.");
        }
    }

}
