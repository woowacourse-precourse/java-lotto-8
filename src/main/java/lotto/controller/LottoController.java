package lotto.controller;

import java.util.List;
import java.util.function.Supplier;
import lotto.constant.LottoPolicy;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoResults;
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

    public void start() {
        int ticketCount = getTicketCount();
        List<Lotto> lottos = purchaseLottos(ticketCount);
        WinningLotto winningLotto = getWinningLotto(getWinningNumbers());
        calculateResults(winningLotto, lottos, ticketCount * LottoPolicy.LOTTO_PRICE);
    }

    private int getTicketCount() {
        return retryUntilValid(() -> {
            String purchaseAmount = inputView.requestPurchaseAmount();
            outputView.printEmptyLine();
            return lottoService.ticketCount(purchaseAmount);
        });
    }

    private List<Lotto> purchaseLottos(int ticketCount) {
        List<Lotto> tickets = lottoService.purchaseLottos(ticketCount);
        outputView.printPurchasedCount(tickets.size());
        outputView.printPurchasedLotto(tickets);
        outputView.printEmptyLine();
        return tickets;
    }

    private Lotto getWinningNumbers() {
        return retryUntilValid(() -> {
            String winningNumbers = inputView.requestWinningNumbers();
            outputView.printEmptyLine();
            return lottoService.createLottoFrom(winningNumbers);
        });
    }

    private WinningLotto getWinningLotto(Lotto winningNumbers) {
        return retryUntilValid(() -> {
            String bonusInput = inputView.requestBonusNumber();
            outputView.printEmptyLine();
            BonusNumber bonusNumber = lottoService.createBonusNumberFrom(bonusInput);
            return lottoService.assembleWinningLotto(winningNumbers, bonusNumber);
        });
    }

    private void calculateResults(WinningLotto winningLotto, List<Lotto> lottos, int spent) {
        LottoResults lottoResults = lottoService.calculateResults(winningLotto, lottos);
        outputView.printStatistics();
        outputView.printStatisticsResults(lottoResults);

        double yield = lottoService.calculateYieldPercent(lottoResults, spent);
        outputView.printYields(yield);
    }

    private <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
