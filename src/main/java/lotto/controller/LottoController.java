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

        WinningLotto winningLotto = inputWinningNumbers();
        WinningResult result = lottoService.calculateResult(lottos, winningLotto);
        outputView.printWinningResult(result, purchaseAmount);
    }

    private WinningLotto inputWinningNumbers() {
        Lotto winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
