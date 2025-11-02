package lotto.domain;

import static lotto.common.constants.ErrorMessage.ERROR_DUPLICATED;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import java.util.List;

public class WinningNumbers {

    private final LottoNumbers lottoNumbers;
    private final BonusNumber bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        this.lottoNumbers = new LottoNumbers(numbers);
        this.bonusNumber = new BonusNumber(bonus);
        validateBonus();
    }

    private void validateBonus() {
        if (lottoNumbers.contains(bonusNumber.getBonusNumber())) {
            throw illegalArgumentException(ERROR_DUPLICATED);
        }
    }

    public Rank rankOf(Lotto lotto) {
        int match = lotto.matchCountWith(lottoNumbers);
        boolean bonusMatched = lotto.contains(bonusNumber.getBonusNumber());
        return Rank.of(match, bonusMatched);
    }
}
