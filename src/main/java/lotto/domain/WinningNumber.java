package lotto.domain;

import java.util.Set;
import java.util.TreeSet;

public class WinningNumber {
    Set<Integer> winningNumbers;
    int winningBonusNumber;

    public WinningNumber(Set<Integer> winningNumbers, int winningBonusNumber) {
        validate(winningNumbers, winningBonusNumber);
        this.winningNumbers = winningNumbers;
        this.winningBonusNumber = winningBonusNumber;
    }

    public static WinningNumber of(String winningNumbersString, int winningBonusNumber) {
        Set<Integer> winningNumbers = parseSet(winningNumbersString);

        return new WinningNumber(winningNumbers, winningBonusNumber);
    }

    public int countSameNumbers(Lotto lotto) {
        return lotto.countSameNumbers(winningNumbers);
    }

    public boolean isBonusNumberContains(Lotto lotto) {
        return lotto.isBonusNumberContains(winningBonusNumber);
    }

    private static Set<Integer> parseSet(String winningNumbersString) {
        if (winningNumbersString == null || winningNumbersString.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력하세요.");
        }

        Set<Integer> winningNumbers = new TreeSet<>();
        for (String winningNumber : winningNumbersString.split(",")) {
            winningNumbers.add(parseInt(winningNumber.trim()));
        }
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        return winningNumbers;
    }

    private static int parseInt(String winningNumbersString) {
        try {
            return Integer.parseInt(winningNumbersString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력하세요.");
        }
    }

    private void validate(Set<Integer> winningNumbers, int winningBonusNumber) {
        for (int n : winningNumbers) {
            requireRange(n);
        }
        requireRange(winningBonusNumber);

        if (winningNumbers.contains(winningBonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 동일할 수 없습니다.");
        }
    }

    private void requireRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
