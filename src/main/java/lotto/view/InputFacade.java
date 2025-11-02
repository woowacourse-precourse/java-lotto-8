package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;

import java.util.List;

public class InputFacade {
    private final InputView inputView;
    private final OutputView outputView;

    public InputFacade(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public Money readPurchaseAmount() {
        return retryUntilValid(() -> {
            int amount = inputView.readPurchaseAmount();
            return new Money(amount);
        });
    }

    public WinningNumbers readWinningNumbers() {
        Lotto winningLotto = readWinningLotto();
        int bonusNumber = readBonusNumber(winningLotto);
        return new WinningNumbers(winningLotto, bonusNumber);
    }

    private Lotto readWinningLotto() {
        return retryUntilValid(() -> {
            List<Integer> numbers = inputView.readWinningNumbers();
            return new Lotto(numbers);
        });
    }

    private int readBonusNumber(Lotto winningLotto) {
        return retryUntilValid(() -> {
            int bonusNumber = inputView.readBonusNumber();
            new WinningNumbers(winningLotto, bonusNumber);
            return bonusNumber;
        });
    }

    private <T> T retryUntilValid(InputSupplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    @FunctionalInterface
    private interface InputSupplier<T> {
        T get() throws IllegalArgumentException;
    }
}
