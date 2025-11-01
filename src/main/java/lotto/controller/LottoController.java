package lotto.controller;

import lotto.Lottos;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService = new LottoService();
    public void runLotto(){
        int inputMoney = InputView.inputMoney();
        Lottos lottos = lottoService.createLottos(inputMoney);
        OutputView.printLottos(lottos);
    }

}
