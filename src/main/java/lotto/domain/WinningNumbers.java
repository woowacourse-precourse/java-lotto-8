package lotto.domain;

import java.util.List;

public class WinningNumbers {
    private final LottoNumbers numbers;
    private final BonusNumber bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        this.numbers = new LottoNumbers(numbers);
        this.bonusNumber = new BonusNumber(bonusNumber, numbers);
    }

    public LottoRank judgeRank(Lotto lotto) {
        MatchCount matchCount = lotto.countMatches(numbers);
        boolean bonusMatch = lotto.matches(bonusNumber);
        return LottoRank.determineRank(matchCount, bonusMatch);
    }
}
