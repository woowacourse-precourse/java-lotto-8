package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoStore;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();
    private final LottoStore lottoStore = new LottoStore();

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        List<Lotto> purchasedLottos = lottoStore.purchaseLottos(purchaseAmount);
        outputView.printPurchasedLottos(purchasedLottos);

        WinningLotto winningLotto = createWinningLotto();
        Map<Rank, Integer> results = lottoService.calculateResults(purchasedLottos, winningLotto);
        double profitRate = lottoService.calculateProfitRate(results, purchaseAmount);

        outputView.printResults(results, profitRate);
    }

    private WinningLotto createWinningLotto() {
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
