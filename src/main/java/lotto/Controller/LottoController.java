package lotto.Controller;

import java.util.List;
import java.util.function.Supplier;
import lotto.Domain.Lotto;
import lotto.Service.LottoMachine;
import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int purchaseAmount = readWithRetry(inputView::readPurchaseAmount);
        List<Lotto> lottos = lottoMachine.purchase(purchaseAmount);
        outputView.printLottos(lottos);

        // 테스트 필요
        List<Integer> winningNumbers = readWithRetry(inputView::readWinningNumbers);
        int bonusNumber = readWithRetry(() -> inputView.readBonusNumber(winningNumbers));
    }

    private <T> T readWithRetry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

}
