package lotto.game;

import java.util.Map;
import lotto.lotto.LottoRank;
import lotto.lotto.LottoBundle;
import lotto.lotto.WinningLotto;
import lotto.util.InputHandler;
import lotto.util.Printer;

public class LottoGame {

    private final InputHandler inputHandler;
    private final Printer printer;
    private final LottoMachine lottoMachine;

    public LottoGame(
            InputHandler inputHandler,
            Printer printer,
            LottoMachine lottoMachine
    ) {
        this.inputHandler = inputHandler;
        this.printer = printer;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        Money purchaseAmount = inputHandler.getPurchaseAmount();
        LottoBundle buyTicket = lottoMachine.buy(purchaseAmount);
        printer.printLottoBundle(buyTicket);

        WinningLotto winningLotto = inputHandler.getWinningLotto();
        Map<LottoRank, Long> lottoBundleData = buyTicket.countByRank(winningLotto);

        LottoStatics lottoStatics = new LottoStatics(lottoBundleData, purchaseAmount);
        printer.printResult(lottoBundleData, lottoStatics.calculateProfitRatio());
    }

}
