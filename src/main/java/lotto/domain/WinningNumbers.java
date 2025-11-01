package lotto.domain;

import java.util.List;

public record WinningNumbers(
        BasicNumbers basicNumbers,
        BonusNumber bonusNumber
) {

    public WinningNumbers {
        validateDuplication(basicNumbers, bonusNumber);
    }

    public Rank determineRank(Lotto lotto) {
        int correctBasicCount = lotto.countSameNumber(basicNumbers.numbers());
        int correctBonusCount = lotto.countSameNumber(List.of(bonusNumber.number()));

        return Rank.of(correctBasicCount, correctBonusCount);
    }

    private void validateDuplication(BasicNumbers basicNumbers, BonusNumber bonusNumber) {
        if (basicNumbers.hasNumber(bonusNumber.number())) {
            throw new IllegalArgumentException("당첨 번호와 보너스 번호는 모두 중복되면 안됩니다.");
        }
    }
}
