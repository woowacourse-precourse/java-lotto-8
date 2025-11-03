package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoStore;
import lotto.domain.WinningLotto;
import lotto.domain.Rank;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final LottoStore lottoStore;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoService = new LottoService();
        this.lottoStore = new LottoStore();
    }

    public void run() {
        try {
            int purchaseAmount = inputView.readPurchaseAmount();
            List<Lotto> purchasedLottos = lottoStore.purchaseLottos(purchaseAmount);
            outputView.printPurchasedLottos(purchasedLottos);

            WinningLotto winningLotto = createWinningLotto();
            Map<Rank, Integer> results = lottoService.calculateResults(purchasedLottos, winningLotto);
            double profitRate = lottoService.calculateProfitRate(results, purchaseAmount);

            outputView.printResults(results, profitRate);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            run(); // 잘못된 입력 시 다시 시작
        }
    }

    private WinningLotto createWinningLotto() {
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
