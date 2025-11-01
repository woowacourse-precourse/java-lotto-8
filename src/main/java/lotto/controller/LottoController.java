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
        int purchaseAmount = retryUntilValid(inputView::readPurchaseAmount);
        Money money = new Money(purchaseAmount);

        // TODO: 추가 기능 구현에 따른 코드 작성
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
