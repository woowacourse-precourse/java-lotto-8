package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rule;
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

        Lotto winnerNumbers = createWinnerNumbersWithRetry();
        int bonusNumber = createBonusNumberWithRetry(winnerNumbers);

        Map<Rule, Integer> result = lottoService.calculateResult(lottos, winnerNumbers, bonusNumber);
        double profitRate = lottoService.calculateProfitRate(result, money);
        outputView.writeResult(result);
        outputView.writeProfitRate(profitRate);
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

    private Lotto createWinnerNumbersWithRetry() {
        while (true) {
            try {
                String winnerNumbersInput = inputView.readWinnerNumbers();
                return lottoService.createWinnerNumbers(winnerNumbersInput);
            } catch (IllegalArgumentException e) {
                outputView.writeError(e.getMessage());
            }
        }
    }

    private int createBonusNumberWithRetry(Lotto winnerNumbers) {
        while (true) {
            try {
                String bonusNumberInput = inputView.readBonusNumber();
                int bonusNumber = lottoService.createBonusNumber(bonusNumberInput);

                lottoService.validateBonusNumberDuplication(winnerNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                outputView.writeError(e.getMessage());
            }
        }
    }
}
