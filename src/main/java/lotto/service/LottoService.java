package lotto.service;

import lotto.model.BonusNumber;
import lotto.model.Lottos;
import lotto.model.PurchaseAmount;
import lotto.model.WinningLotto;
import lotto.model.WinningStatistics;

public interface LottoService {
    Lottos generateLottos(int amount);

    WinningLotto winningLottoNumbers(String numbers);

    BonusNumber createBonusNumber(int number);

    WinningStatistics calculateStatistics(PurchaseAmount purchaseAmount);
}
