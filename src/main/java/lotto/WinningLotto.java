package lotto;

import java.util.List;

public class WinningLotto {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank match(List<Integer> userLotto) {
        int matchCount = countMatch(winningNumbers, userLotto);
        boolean bonusMatched = userLotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatched);
    }

    private int countMatch(List<Integer> winningNumbers, List<Integer> userLotto) {
        return (int) userLotto.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
