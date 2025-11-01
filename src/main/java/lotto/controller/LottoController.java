package lotto.controller;

import java.util.function.Supplier;
import lotto.domain.Money;
import lotto.view.input.InputView;

public class LottoController {

    private final InputView inputView;

    public LottoController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        Money money = retryUntilValid(() -> {
            int purchaseAmount = inputView.readPurchaseAmount();
            return new Money(purchaseAmount);
        });

    }

    private <T> T retryUntilValid(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
