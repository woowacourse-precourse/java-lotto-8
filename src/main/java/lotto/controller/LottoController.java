package lotto.controller;

import lotto.Lotto;
import lotto.LottoRank;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    LottoService lottoService = new LottoService();

    public LottoController(InputView inputView, OutputView outputView, LottoService service) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = service;
    }

    public void start(){
        int cost = inputView.printCost();

        lottoService.validateCost(cost);

        List<Lotto> lottos= lottoService.generateLottos(cost);
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = inputView.inputWinningNumbers();
        lottoService.validateWinningNumbers(winningNumbers);

        int bonusNumber = inputView.inputBonusNumber();
        lottoService.validateBonusNumber(winningNumbers,bonusNumber);

        Map<LottoRank, Integer> lottosRanking = lottoService.calculatorLotto(lottos, winningNumbers, bonusNumber);
        double rate = lottoService.calculateRate(lottosRanking, lottos.size());
        outputView.printResult(lottosRanking, rate);

    }
}
