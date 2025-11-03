package lotto;

import java.util.List;

public class LottoRankCalculator {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoRankCalculator(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        for (int n : winningNumbers) {
            InputValidator.checkRange(n);
        }
        InputValidator.checkDuplicate(winningNumbers);
    }

    public Rank calculateRank(List<Integer> lottoNumbers) {
        int matchCount = 0;
        for (int num : lottoNumbers) {
            if (winningNumbers.contains(num)) matchCount++;
        }
        boolean bonusMatch = lottoNumbers.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }
}
