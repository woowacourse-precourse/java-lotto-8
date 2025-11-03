package lotto.domain;

import java.util.Set;
import lotto.util.ParseAny;

public class WinningNumber {
    Set<Integer> winningNumbers;
    int winningBonusNumber;

    public WinningNumber(Set<Integer> winningNumbers, int winningBonusNumber) {
        validate(winningNumbers, winningBonusNumber);
        this.winningNumbers = winningNumbers;
        this.winningBonusNumber = winningBonusNumber;
    }

    public static WinningNumber of(String winningNumbers, int winningBonusNumber) {
        Set<Integer> verifiedWinningNumbers = ParseAny.parseSet(winningNumbers);

        return new WinningNumber(verifiedWinningNumbers, winningBonusNumber);
    }

    public int countSameNumbers(Lotto lotto) {
        return lotto.countSameNumbers(winningNumbers);
    }

    public boolean isBonusNumberContains(Lotto lotto) {
        return lotto.isBonusNumberContains(winningBonusNumber);
    }

    public static void requireRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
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
}
