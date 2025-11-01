package lotto.controller;

import java.util.List;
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
        String purchaseAmount = getPurchaseAmount();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);
        WinningLotto winningLotto = getWinningLotto();
        calculateResults(winningLotto, lottos, purchaseAmount);
    }

    private String getPurchaseAmount() {
        String purchaseAmount = inputView.requestPurchaseAmount();
        outputView.printEmptyLine();
        return purchaseAmount;
    }

    private List<Lotto> purchaseLottos(String purchaseAmount) {
        List<Lotto> lottos = lottoService.buyLotto(purchaseAmount);
        outputView.printPurchasedCount(lottos.size());
        outputView.printPurchasedLotto(lottos);
        outputView.printEmptyLine();
        return lottos;
    }

    private WinningLotto getWinningLotto() {
        String winningNumbers = inputView.requestWinningNumbers();
        outputView.printEmptyLine();

        String bonusNumber = inputView.requestBonusNumber();
        outputView.printEmptyLine();

        return lottoService.createWinningLotto(winningNumbers, bonusNumber);
    }

    private void calculateResults(WinningLotto winningLotto, List<Lotto> lottos, String purchaseAmount) {
        LottoResults lottoResults = lottoService.calculateResult(winningLotto, lottos);
        outputView.printStatistics();
        outputView.printStatisticsResults(lottoResults);

        double yield = lottoService.calculateYield(lottoResults, purchaseAmount);
        outputView.printYields(yield);
    }
}
