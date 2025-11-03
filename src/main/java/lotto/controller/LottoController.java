package lotto.controller;

import lotto.domain.Lottos;
import lotto.domain.Ranking;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        int money = inputMoney();
        Lottos lottos = lottoService.buy(money);
        outputView.printLottos(lottos);

        WinningLotto winningLotto = inputWinningLotto();
        Ranking ranking = lottoService.calculate(lottos, winningLotto, money);
        outputView.printRanking(ranking);
    }

    private int inputMoney() {
        while (true) {
            try {
                return inputView.inputMoney();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinningLotto inputWinningLotto() {
        while (true) {
            try {
                return inputView.inputWinningLotto();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
