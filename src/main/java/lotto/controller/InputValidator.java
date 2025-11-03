package lotto.controller;

import java.util.List;

public class InputValidator {

    public boolean validatePurchaseAmount(Integer purChaseAmount) {

        if ((purChaseAmount % 1000) != 0) {
            throw new IllegalArgumentException("[ERROR] 입력이 1000으로 나누어 떨어져야 합니다.");
        }

        return true;
    }

    public boolean validateWinnerNumber(List<Integer> winnerNumber) throws IllegalArgumentException { // 1-45사이의 숫자가 들어왔나?

        for (Integer number : winnerNumber) {
            validateRange(number);
        }
        return true;
    }

    public boolean validateBonusNumber(Integer bonusNumber) throws IllegalArgumentException { // 1-45 사이의 숫자인가?

        validateRange(bonusNumber);

        return true;
    }

    void validateRange(Integer number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 1-45사이의 숫자를 입력해야 합니다");
        }
    }
}
