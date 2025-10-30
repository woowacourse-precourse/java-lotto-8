package lotto;

import java.util.List;


public class LottoRankCalculator {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoRankCalculator(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    /**
     * 한 장의 로또 번호를 받아 등수를 계산
     */
    public Rank calculateRank(List<Integer> lottoNumbers) {
        int matchCount = 0;
        for (int num : lottoNumbers) {
            if (winningNumbers.contains(num)) {
                matchCount++;
            }
        }

        boolean bonusMatch = lottoNumbers.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }
}