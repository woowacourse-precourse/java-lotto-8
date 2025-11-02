package lotto.controller;

import java.util.List;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.service.LottoService;
import lotto.view.InputParser;
import lotto.view.InputProcessor;
import lotto.view.InputView;
import lotto.view.OutputView;


public class LottoController {
    private final InputProcessor inputProcessor;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();

        this.inputProcessor = new InputProcessor(inputView, outputView, inputParser);
        this.outputView = outputView;
        this.lottoService = new LottoService();
    }

    public void run() {

        Money money = inputProcessor.readMoney();


        Lottos lottos = purchaseLottos(money);
        outputView.printPurchaseCount(lottos.getCount());
        lottos.getAllLottos().forEach(lotto -> lotto.printSortedOn(outputView));
        outputView.printEmptyLine();

        List<Integer> winningNumbers = inputProcessor.readWinningNumbers();
        int bonusNumber = inputProcessor.readBonusNumber();

        LottoResult result = calculateResult(lottos, winningNumbers, bonusNumber);
        outputView.printWinningStatistics(result, money);
    }


    private Lottos purchaseLottos(Money money) {
        return lottoService.purchaseLottos(money);
    }

    private LottoResult calculateResult(Lottos lottos, List<Integer> winningNumbers, int bonusNumber) {
        return lottoService.calculateResult(lottos, winningNumbers, bonusNumber);
    }

}
