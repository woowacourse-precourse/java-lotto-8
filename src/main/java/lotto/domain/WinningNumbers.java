package lotto.domain;

import lotto.ExceptionMessage;

public class WinningNumbers {
    private final LottoNumbers numbers;
    private final BonusNumber bonus;

    public WinningNumbers(LottoNumbers numbers, BonusNumber bonus) {
        validateDuplication(numbers, bonus);
        this.numbers = numbers;
        this.bonus = bonus;
    }

    public int countMatches(Lotto lotto) {
        return (int) numbers.getNumbers().stream()
                .filter(lotto::contains)
                .count();
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.contains(bonus.getNumber());
    }

    private void validateDuplication(LottoNumbers numbers, BonusNumber bonus) {
        if (numbers.getNumbers()
                .contains(bonus.getNumber())) {
            throw new IllegalArgumentException(ExceptionMessage.DUPLICATED_BONUS_NUMBER);
        }
    }
}
