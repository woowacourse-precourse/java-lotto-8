package lotto.domain;

import static lotto.common.exception.ErrorMessage.DUPLICATE_WINNING_NUMBER_AND_BONUS_NUMBER;

import java.util.List;
import lotto.common.exception.LottoException;

public class WinningLotto {

    private final Lotto value;
    private final LottoNumber bonusNumber;

    public WinningLotto(final Lotto value, final LottoNumber bonusNumber) {
        validateDuplicate(value, bonusNumber);

        this.value = value;
        this.bonusNumber = bonusNumber;
    }

    public Integer matchLottoCount(final Lotto lotto) {
        return (int) lotto.getNumbers().stream()
                .filter(value.getNumbers()::contains)
                .count();
    }

    public Boolean hasBonusNumber(final Lotto lotto) {
        return lotto.getNumbers().contains(bonusNumber);
    }

    private void validateDuplicate(final Lotto winningLotto, final LottoNumber bonusNumber) {
        if (winningLotto.getNumbers().contains(bonusNumber)) {
            throw new LottoException(DUPLICATE_WINNING_NUMBER_AND_BONUS_NUMBER);
        }
    }

    public List<LottoNumber> getValue() {
        return value.getNumbers();
    }

    public Integer getBonusNumber() {
        return bonusNumber.getValue();
    }
}
