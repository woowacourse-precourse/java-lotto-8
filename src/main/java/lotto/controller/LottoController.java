package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(LottoService lottoService, InputView inputView, OutputView outputView) {
        this.lottoService = lottoService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int money = readMoneyWithRetry();
        List<Lotto> lottos = buyLottosWithRetry(money);
        outputView.writeLottos(lottos);
    }

    private int readMoneyWithRetry() {
        while (true) {
            try {
                String moneyInput = inputView.readMoney();
                return lottoService.validateAndParseMoney(moneyInput);
            } catch (IllegalArgumentException e) {
                outputView.writeError(e.getMessage());
            }
        }
    }

    private List<Lotto> buyLottosWithRetry(int money) {
        while (true) {
            try {
                return lottoService.buyLottos(money);
            } catch (IllegalArgumentException e) {
                outputView.writeError(e.getMessage());
            }
        }
    }
}
