package lotto.service;

public class InputValidator {

    public int parseNumber(String number) {
        String regex = "^[0-9]+$";

        if (!number.matches(regex)) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닙니다.");
        }

        return Integer.parseInt(number);
    }

    public void isMinus(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("[ERROR] 음수입니다.");
        }
    }

    public void validateAmountUnit(int money) {
        if (money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 1,000원 단위로 입력해주세요.");
        }
    }
}
