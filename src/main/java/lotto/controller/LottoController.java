package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoPrize;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int amount = readPurchaseAmount();
        Lottos purchasedLottos = purchaseLotto(amount);

        WinningLotto winningLotto = setUpWinningLotto();

        purchasedLottos.judgeAll(winningLotto);

        printLottoResult(amount);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                outputView.printLottoPurchaseAmountPrompt();
                return inputView.readLottoPurchaseAmount();
            } catch (NumberFormatException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private Lottos purchaseLotto(int amount) {
        while (true) {
            try {
                Lottos purchasedLottos = lottoMachine.purchaseLottos(amount);
                outputView.printPurchaseLottos(purchasedLottos);
                return purchasedLottos;
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private Lotto readWinningNumbers() {
        while (true) {
            try {
                outputView.printWinningNumbersPrompt();
                List<Integer> winningNumbers = inputView.readWinningNumbers();
                return new Lotto(winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private int readBonusNumber() {
        while (true) {
            try {
                outputView.printBonusNumberPrompt();
                return inputView.readBonusNumber();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private WinningLotto setUpWinningLotto() {
        while (true) {
            try {
                Lotto lotto = readWinningNumbers();
                int bonusNumber = readBonusNumber();
                return new WinningLotto(lotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private void printLottoResult(int amount) {
        outputView.printWinningResult();

        double totalReward = LottoPrize.totalReward();
        outputView.printReturnRate(totalReward / amount * 100);
    }
}
