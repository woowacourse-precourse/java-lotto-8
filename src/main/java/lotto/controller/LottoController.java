package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Result;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        int lottoMoney = inputView.inputLottoMoney();
        lottoService.purchaseLotto(lottoMoney);
        outputView.printLottos(lottoService.getPurchasedLottos());

        Lotto winningNumbers = inputView.inputWinningNumbers();
        int bonusNumber = inputView.inputBonusNumber(winningNumbers);
        Result result = lottoService.calculateResult(winningNumbers, bonusNumber);

        outputView.printResult(result);
        outputView.printProfitRate(result, lottoMoney);
    }
}
