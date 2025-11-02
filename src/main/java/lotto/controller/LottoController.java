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
        // 로또 구입 금액 입력
        int cost = inputView.printCost();
        lottoService.validateCost(cost);
        // 로또 발행
        List<Lotto> lottos= lottoService.generateLottos(cost);
        outputView.printLottos(lottos);
        // 당첨 번호 입력
        List<Integer> winningNumbers = inputView.inputWinningNumbers();
        lottoService.validateWinningNumbers(winningNumbers);
        // 보너스 번호 입력
        int bonusNumber = inputView.inputBonusNumber();
        lottoService.validateBonusNumber(winningNumbers,bonusNumber);
        // 당첨 결과 출력
        Map<LottoRank, Integer> lottosRanking = lottoService.calculatorLotto(lottos, winningNumbers, bonusNumber);
        double rate = lottoService.calculateRate(lottosRanking, lottos.size());
        outputView.printResult(lottosRanking, rate);

    }
}
