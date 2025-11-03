package lotto.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Money;
import lotto.model.RankType;
import lotto.service.EvaluationService;
import lotto.service.InputService;
import lotto.service.LottoFactory;
import lotto.service.ProfitCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoFactory lottoFactory;
    private final InputService inputService;
    private final EvaluationService evaluationService;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoFactory = new LottoFactory();
        this.inputService = new InputService(inputView);
        this.evaluationService = new EvaluationService();
    }

    public void run() {
        Money money = inputService.requestMoney();
        List<Lotto> lottos = lottoFactory.createLottos(money.ticketCount());

        outputView.printPurchaseCount(money.ticketCount());
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = inputService.requestWinningNumbers();
        int bonusNumber = inputService.requestBonusNumber(winningNumbers);

        Map<RankType, Integer> result = evaluationService.evaluate(lottos, winningNumbers, bonusNumber);
        outputView.printResult(new HashMap<>(result));

        double profitRate = ProfitCalculator.calculateProfitRate(result, money.getAmount());
        outputView.printProfitRate(profitRate);
    }
}