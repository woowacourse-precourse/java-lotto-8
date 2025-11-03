package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoWinningCounts;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    private int purchaseAmount;
    private Lottos purchasedLottos;
    private WinningLotto winningLotto;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        purchaseLotto();

        setUpWinningLotto();

        judgeLottos();
    }

    private void purchaseLotto() {
        while (true) {
            try {
                readAmount();
                purchase();
                break;
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private void readAmount() {
        outputView.printLottoPurchaseAmountPrompt();
        purchaseAmount = inputView.readLottoPurchaseAmount();
    }

    private void purchase() {
        purchasedLottos = lottoMachine.purchaseLottos(purchaseAmount);
        outputView.printPurchaseLottos(purchasedLottos);
    }

    private void setUpWinningLotto() {
        while (true) {
            Lotto lotto = readWinningNumbers();
            int bonusNumber = readBonusNumber();
            try {
                winningLotto = new WinningLotto(lotto, bonusNumber);
                break;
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

    private void judgeLottos() {
        LottoWinningCounts lottoWinningCounts = purchasedLottos.judgeAll(winningLotto);

        printLottoResult(lottoWinningCounts);
    }

    private void printLottoResult(LottoWinningCounts lottoWinningCounts) {
        outputView.printWinningResult(lottoWinningCounts);

        double returnRate = (double) lottoWinningCounts.totalReward() / purchaseAmount * 100;
        outputView.printReturnRate(returnRate);
    }
}
