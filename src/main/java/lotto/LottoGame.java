package lotto;

import java.util.List;
import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.generator.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGame {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoGame(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);
        outputView.printLottos(lottos);

        WinningLotto winningLotto = readWinningLottoWithRetry();
        LottoResult result = checkResults(lottos, winningLotto);

        printResults(result, purchaseAmount);
    }

    private PurchaseAmount readPurchaseAmountWithRetry() {
        return retryOnError(() -> {
            int amount = inputView.readPurchaseAmount();
            return new PurchaseAmount(amount);
        });
    }

    private <T> T retryOnError(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(PurchaseAmount purchaseAmount) {
        int count = purchaseAmount.calculateLottoCount();
        return lottoMachine.generateLottos(count);
    }

    private WinningLotto readWinningLottoWithRetry() {
        Lotto winningNumbers = retryOnError(() -> {
            List<Integer> numbers = inputView.readWinningNumbers();
            return new Lotto(numbers);
        });
        int bonusNumber = retryOnError(inputView::readBonusNumber);

        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private LottoResult checkResults(List<Lotto> lottos, WinningLotto winningLotto) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            result.add(rank);
        }
        return result;
    }

    private void printResults(LottoResult result, PurchaseAmount purchaseAmount) {
        int amount = purchaseAmount.getAmount();
        double returnRate = result.calculateReturnRate(amount);
        outputView.printResult(result, returnRate);
    }
}
