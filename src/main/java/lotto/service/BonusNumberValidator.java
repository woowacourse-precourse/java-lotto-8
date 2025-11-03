package lotto.service;

import lotto.model.Lotto;

import java.util.List;

public class BonusNumberValidator {

    private static final String REGEX = "^[0-9]+$";

    public int validateBonusNumber(String inputNumber, Lotto lotto) {
        validateNullValue(inputNumber);
        validateNumber(inputNumber);
        int number = Integer.parseInt(inputNumber);
        validateRange(number);
        validateDuplicateBonus(lotto, number);
        return number;
    }

    private static void validateDuplicateBonus(Lotto lotto, int number) {
        List<Integer> lottoNumbers = lotto.getNumbers();
        if (lottoNumbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
        }
    }

    private static void validateRange(int number) {
        if (number > 45 || number < 1) {
            throw new IllegalArgumentException("[ERROR] 1~45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateNumber(String inputNumber) {
        if (!inputNumber.matches(REGEX)) {
            throw new IllegalArgumentException("[ERROR] 숫자 형식이여야 합니다.");
        }
    }

    private static void validateNullValue(String inputNumber) {
        if (inputNumber == null || inputNumber.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 빈 문자열입니다.");
        }
    }
}
