package lotto;

import java.util.List;

public class BonusNumber {
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final String ERROR_INVALID_RANGE = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    private static final String ERROR_DUPLICATE_WITH_WINNING = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private final int number;

    public BonusNumber(int number, List<Integer> winningNumbers) {
        validate(number, winningNumbers);
        this.number = number;
    }

    private void validate(int number, List<Integer> winningNumbers) {
        validateRange(number);
        validateDuplicate(number, winningNumbers);
    }

    private void validateRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ERROR_INVALID_RANGE);
        }
    }

    private void validateDuplicate(int number, List<Integer> winningNumbers) {
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_WITH_WINNING);
        }
    }

    public int getNumber() {
        return number;
    }
}

