package lotto;

public class AmountInputFormatUtil {
    public static final int DIVIDE_SCALE_POINT = 1000;

    public boolean checkValidation(String input) {
        validateNull(input);
        validateType(input);
        validateAmountFormat(Integer.parseInt(input));
        return true;
    }

    private void validateNull(String input) {
        if(input == null) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액을 입력해주세요.");
        }
    }

    private void validateType(String input) {
        try {
            Integer.valueOf(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액을 정수로 입력해주세요.");
        }
    }

    private void validateAmountFormat(int amount) {
        if (amount % DIVIDE_SCALE_POINT != 0) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액은 1000원 단위로 나누어 떨어져야합니다.");
        }
    }
}
