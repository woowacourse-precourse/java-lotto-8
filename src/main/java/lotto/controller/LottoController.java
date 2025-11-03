package lotto.controller;

import lotto.domain.LottoBuyer;
import lotto.domain.LottoFactory;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.factory.RandomLottoFactory;
import lotto.view.IOView;

public class LottoController {

    private final IOView ioView;
    private final LottoFactory lottoFactory;

    public LottoController() {
        this.ioView = new IOView();
        this.lottoFactory = new RandomLottoFactory();
    }

    public void run() {
        try {
            LottoBuyer lottoBuyer = createLottoBuyer();
            lottoBuyer.buyLottos(lottoFactory);
            ioView.printLottoCount(lottoBuyer.getLottoCount());
            ioView.printLottos(lottoBuyer.getLottos());

            WinningLotto winningLotto = createWinningLotto();

            LottoResult result = new LottoResult(lottoBuyer.getLottos(), winningLotto);
            double profitRate = result.calculateProfitRate(lottoBuyer.getPurchaseAmount());

            ioView.printWinningStatistics(result.getStatistics());
            ioView.printTotalProfitRate(profitRate);
        } catch (IllegalArgumentException e) {
            ioView.printError(e.getMessage());
        }
    }

    private LottoBuyer createLottoBuyer() {
        String purchaseAmount = ioView.readPurchaseAmount();
        return new LottoBuyer(purchaseAmount, 1000);
    }

    private WinningLotto createWinningLotto() {
        String mainNumbersInput = ioView.readWinningNumbers();
        String bonusNumberInput = ioView.readBonusNumber();
        return new WinningLotto(mainNumbersInput, bonusNumberInput);
    }
}