package lotto.util;

import lotto.view.OutputView;

import java.util.function.Supplier;

public final class RetryExecutor {
    private RetryExecutor() {
    }

    public static <T> T executeWithRetry(final Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
