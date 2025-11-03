package lotto.controller;

import java.util.List;
import lotto.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoStore;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoStore lottoStore;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoStore = new LottoStore();
    }

    public void run() {
        int purchaseAmount = inputView.getPurchaseAmount();

        List<Lotto> userLottos = lottoStore.purchaseLottos(purchaseAmount);
        outputView.printPurchasedLottos(userLottos);

        WinningLotto winningLotto = createWinningLotto();

        LottoResult result = new LottoResult(userLottos, winningLotto);
        outputView.printStatistics(result, purchaseAmount);
    }

    private WinningLotto createWinningLotto() {
        while (true) {
            try {
                Lotto winningNumbers = new Lotto(inputView.getWinningNumbers());
                int bonusNumber = inputView.getBonusNumber();

                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {

                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}