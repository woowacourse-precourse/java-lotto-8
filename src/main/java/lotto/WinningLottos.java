package lotto;

import lotto.exception.DuplicateBonusNumberException;

public class WinningLottos {

    private final Lotto lotto;
    private final LottoNumber bonusNumber;

    public WinningLottos(Lotto lotto, LottoNumber bonusNumber) throws DuplicateBonusNumberException {
        validate(lotto,bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto lotto, LottoNumber bonusNumber) {
        if(lotto.contains(bonusNumber)){
            throw new DuplicateBonusNumberException("Bonus number cannot be duplicate with winning numbers.");
        }
    }
}
