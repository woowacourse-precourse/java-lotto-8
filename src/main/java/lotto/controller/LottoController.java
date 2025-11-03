package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.domain.WinningResult;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        int purchaseAmount = inputView.getPurchaseAmount();
        Lottos lottos = lottoService.createLottos(purchaseAmount);
        outputView.printLottos(lottos);

        Lotto winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber(winningNumbers);
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        WinningResult result = lottoService.calculateResult(lottos, winningLotto);
        outputView.printWinningResult(result, purchaseAmount);
    }
}
