package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Result;
import lotto.domain.WinningCombination;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        Lottos lottos = purchaseLottos(purchaseAmount);
        evaluateLotto(lottos, purchaseAmount);
    }

    private PurchaseAmount readPurchaseAmount() {
        try {
            outputView.printPurchaseAmountRequest();
            return PurchaseAmount.fromInput(inputView.readInput());
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return readPurchaseAmount();
        }
    }

    private Lottos purchaseLottos(PurchaseAmount purchaseAmount) {
        Lottos lottos = Lottos.generateRandomLottos(purchaseAmount);
        printPurchasedLotto(lottos);
        return lottos;
    }

    private void printPurchasedLotto(Lottos lottos) {
        List<List<Integer>> purchasedLottos = lottos.getLottos().stream()
                .map(this::lottoNumbers)
                .toList();

        outputView.printPurchasedLottos(purchasedLottos);
    }

    private List<Integer> lottoNumbers(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(LottoNumber::getNumber)
                .toList();
    }

    private void evaluateLotto(Lottos lottos, PurchaseAmount purchaseAmount) {
        Lotto winningNumber = readWinningNumber();
        WinningCombination winningCombination = generateWinningCombination(winningNumber);

        Result result = Result.of(lottos, winningCombination);

        printLottoResult(result, purchaseAmount);
    }

    private Lotto readWinningNumber() {
        try {
            outputView.printWinningNumbersRequest();
            return Lotto.fromInput(inputView.readInput());
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return readWinningNumber();
        }
    }

    private WinningCombination generateWinningCombination(Lotto winningNumber) {
        try {
            outputView.printBonusNumberRequest();
            LottoNumber bonusNumber = LottoNumber.fromInput(inputView.readInput());
            return WinningCombination.of(winningNumber, bonusNumber);
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return generateWinningCombination(winningNumber);
        }
    }

    private void printLottoResult(Result result, PurchaseAmount purchaseAmount) {
        outputView.printResult(result.getResult());
        outputView.printProfitRate(result.getPrize(), purchaseAmount.getAmount());
    }
}
