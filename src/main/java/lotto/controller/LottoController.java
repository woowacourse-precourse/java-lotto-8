package lotto.controller;

import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.Money;
import lotto.domain.PurchasedLottos;
import lotto.util.LottoParser;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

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
        Money money = getMoney();
        PurchasedLottos lottos = lottoMachine.issue(money);
        outputView.printPurchasedLottos(lottos);

        Lotto winningNumbers = getWinningNumbers();

    }

    private Money getMoney() {
        return retryUntilValid(() -> {
            int purchaseAmount = inputView.readPurchaseAmount();
            return new Money(purchaseAmount);
        });
    }

    private Lotto getWinningNumbers() {
        return retryUntilValid(() -> {
            String rawNumbers = inputView.readWinningNumbers();
            return LottoParser.parse(rawNumbers);
        });
    }

    private <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
