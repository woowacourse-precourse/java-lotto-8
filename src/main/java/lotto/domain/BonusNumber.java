package lotto.domain;

import lotto.constants.LottoConstants;

public class BonusNumber {
    private final int number;

    public BonusNumber(String input, WinningNumbers winningNumbers) {
        int parsedNumber = parseNumber(input);
        validateNumber(parsedNumber, winningNumbers);
        this.number = parsedNumber;
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    private void validateNumber(int number, WinningNumbers winningNumbers) {
        validateRange(number);
        validateDuplicate(number, winningNumbers);
    }

    private void validateRange(int number) {
        if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateDuplicate(int number, WinningNumbers winningNumbers) {
        if (isDuplicateWithWinningNumbers(number, winningNumbers)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private boolean isDuplicateWithWinningNumbers(int number, WinningNumbers winningNumbers) {
        return winningNumbers.containsNumber(number);
    }

    public boolean isSame(int number) {
        return this.number == number;
    }

    public boolean isContainedIn(lotto.Lotto lotto) {
        return lotto.contains(number);
    }
}

