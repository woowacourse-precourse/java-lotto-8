package lotto.validation;

import lotto.exception.CustomException;

public class Validation {
    public static void isNumber(String input) {
        if (input == null || input.isEmpty()) {
            throw new CustomException("숫자를 입력해주세요.");
        }
    }

    public static void isAmountMoneyType(Integer money) {
        if (money % 1000 != 0) {
            throw new CustomException("구매 가능 단위는 1,000원 단위 입니다.");
        }
    }
}
