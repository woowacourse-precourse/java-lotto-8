package lotto.controller;

import lotto.model.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        List<Lotto> lottos = lottoMachine.createLottos(purchaseAmount);

        outputView.printPurchaseAmount(purchaseAmount);
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        ResultCalculator resultCalculator = new ResultCalculator();
        Map<Rank, Integer> result = resultCalculator.calculate(lottos, winningLotto);

        Statistics statistics = new Statistics(result, purchaseAmount);
        outputView.printStatistics(statistics);
    }
}
