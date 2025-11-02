package lotto.service;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;

public class WinningLottoService {

    public WinningLottoService() {

    }

    public WinningLotto createWinningLotto(Lotto lotto, BonusNumber bonusNumber) {
        return new WinningLotto(lotto, bonusNumber);
    }
}