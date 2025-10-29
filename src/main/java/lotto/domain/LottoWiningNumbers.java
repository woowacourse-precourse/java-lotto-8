package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;

import java.util.List;

import static lotto.domain.lotto.LottoErrorMessage.DUPLICATE_BONUS_NUMBER;

public class LottoWiningNumbers {

    private final Lotto mainLottoNumber;
    private final LottoBonusNumber bonusNumber;

    public LottoWiningNumbers(Lotto mainLottoNumber, LottoBonusNumber bonusNumber) {
        validate(mainLottoNumber.getNumbers(), bonusNumber.getBonusNumber());

        this.mainLottoNumber = mainLottoNumber;
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }
}
