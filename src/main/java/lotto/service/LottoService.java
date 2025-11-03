package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Result;
import lotto.domain.WinningLotto;

import java.util.List;

public class LottoService {
    private Lottos purchasedLottos;
    public void purchaseLotto(int lottoMoney) {
        purchasedLottos = Lottos.createLottos(lottoMoney);
    }

    public Lottos getPurchasedLottos() {
        return purchasedLottos;
    }

    public Result calculateResult(Lotto winningNumbers, int bonusNumber) {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        return new Result(purchasedLottos, winningLotto);
    }
}
