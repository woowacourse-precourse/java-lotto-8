package lotto.util;

import java.util.function.Supplier;
import lotto.view.OutputView;

public final class InputHandler {

    private InputHandler() {
    }

    public static <T> T retryOnInvalidInput(Supplier<T> input) {
        while (true) {
            try {
                return input.get();
            } catch (IllegalArgumentException e) {
                OutputView.showError(e.getMessage());
            }
        }
    }
}
