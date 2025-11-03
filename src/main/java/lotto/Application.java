package lotto;

import lotto.LottoTickets;
import lotto.Rank;
import lotto.WinningLotto;
import lotto.LottoService;
import lotto.InputView;
import lotto.OutputView;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Application {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public Application() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoService = new LottoService();
    }

    public static void main(String[] args) {
        Application application = new Application();
        application.run();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        LottoTickets tickets = lottoService.purchaseLottos(purchaseAmount);
        outputView.printPurchasedTickets(tickets);

        WinningLotto winningLotto = readWinningLottoWithRetry();
        Map<Rank, Long> statistics = tickets.calculateWinningStatistics(winningLotto);
        double profitRate = lottoService.calculateProfitRate(purchaseAmount, statistics);

        outputView.printStatistics(statistics, profitRate);
    }

    private int readPurchaseAmountWithRetry() {
        return retryOnException(inputView::readPurchaseAmount);
    }

    private WinningLotto readWinningLottoWithRetry() {
        List<Integer> winningNumbers = retryOnException(inputView::readWinningNumbers);
        int bonusNumber = retryOnException(inputView::readBonusNumber);
        return retryOnException(() -> new WinningLotto(winningNumbers, bonusNumber));
    }

    private <T> T retryOnException(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return retryOnException(supplier);
        }
    }
}