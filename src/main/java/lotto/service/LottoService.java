package lotto.service;

import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;

public class LottoService {

    private final LottoMachine lottoMachine;

    public LottoService(LottoMachine lottoMachine) {
        this.lottoMachine = lottoMachine;
    }

    public Lottos buyLottos(int purchaseAmount) {
        return lottoMachine.issueLottos(purchaseAmount);
    }

    public LottoResult calculateWinningResult(Lottos userLottos, WinningLotto winningLotto) {
        return userLottos.calculateResult(winningLotto);
    }
}