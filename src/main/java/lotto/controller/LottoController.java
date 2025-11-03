package lotto.controller;

import lotto.domain.LottoBuyer;
import lotto.domain.LottoFactory;
import lotto.factory.RandomLottoFactory;
import lotto.view.IOView;

import lotto.domain.WinningLotto;

public class LottoController {

    private final IOView ioView;
    private final LottoFactory lottoFactory;

    public LottoController() {
        this.ioView = new IOView();
        this.lottoFactory = new RandomLottoFactory();
    }

    public void run() {
        LottoBuyer lottoBuyer = createLottoBuyer();
        lottoBuyer.buyLottos(lottoFactory);

        ioView.printLottoCount(lottoBuyer.getLottoCount());
        ioView.printLottos(lottoBuyer.getLottos());

        WinningLotto winningLotto = createWinningLotto();
    }

    private WinningLotto createWinningLotto() {
        while (true) {
            try {
                String mainNumbersInput = ioView.readWinningNumbers();
                String bonusNumberInput = ioView.readBonusNumber();
                return new WinningLotto(mainNumbersInput, bonusNumberInput);
            } catch (IllegalArgumentException e) {
                ioView.printError(e.getMessage());
            }
        }
    }

    private LottoBuyer createLottoBuyer() {
        while (true) {
            try {
                String purchaseAmount = ioView.readPurchaseAmount();
                // 로또 가격 1000원은 요구사항에 명시된 고정값입니다.
                return new LottoBuyer(purchaseAmount, 1000);
            } catch (IllegalArgumentException e) {
                ioView.printError(e.getMessage());
            }
        }
    }
}
