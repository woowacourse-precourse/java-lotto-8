package lotto.service;

import lotto.model.BonusNumber;
import lotto.model.Lottos;
import lotto.model.WinningLotto;

public interface LottoService {
    Lottos generateLottos(int amount);

    WinningLotto winningLottoNumbers(String numbers);

    BonusNumber createBonusNumber(int number);
}
