package lotto.controller;

import lotto.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    LottoService service = new LottoService();

    public LottoController(InputView inputView, OutputView outputView, LottoService service) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.service = service;
    }

    public void start(){
        int cost = inputView.printCost();

        service.validateCost(cost);
        List<Lotto> lottos= service.generateLottos(cost);
        outputView.printLottos(lottos);
        String[] winningNumbers = inputView.inputWinningNumbers();
        int bonusNumber = inputView.inputBonusNumber();


    }
}
