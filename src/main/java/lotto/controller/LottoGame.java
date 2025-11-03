package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.LottoParser;
import lotto.view.OutputView;

import java.util.List;

public class LottoGame {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    private static final String BONUS_NOT_NUMBER_ERROR = "[ERROR] 보너스 번호는 숫자여야 합니다.";

    public LottoGame() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        PurchaseAmount purchaseAmount = getValidPurchaseAmount();

        Lottos userLottos = lottoMachine.buyLottos(purchaseAmount);
        outputView.printLottoCount(userLottos);
        outputView.printLottos(userLottos);

        WinningLotto winningLotto = getValidWinningLotto();

        Statistics statistics = new Statistics(userLottos, winningLotto);
        outputView.printStatistics(statistics);
        outputView.printProfitRate(statistics, purchaseAmount);
    }

    private PurchaseAmount getValidPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.getPurchaseAmount();
                return new PurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);
            }
        }
    }

    private List<Integer> getValidWinningNumbers() {
        while (true) {
            try {
                String input = inputView.getWinningNumbers();
                return LottoParser.parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);
            }
        }
    }

    private WinningLotto getValidWinningLotto() {
        List<Integer> winningNumbers = getValidWinningNumbers();

        while (true) {
            try {
                String bonusInput = inputView.getBonusNumber();
                int bonusNumber = parseBonusNumber(bonusInput);
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);
            }
        }
    }

    private int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(BONUS_NOT_NUMBER_ERROR);
        }
    }
}
