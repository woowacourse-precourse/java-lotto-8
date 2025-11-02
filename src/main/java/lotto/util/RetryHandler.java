package lotto.util;

import java.util.function.Supplier;
import lotto.view.OutputView;

public final class RetryHandler {

    private RetryHandler() {}

    public static <T> T retryOnInvalidInput(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            } catch (Exception e) {
                throw e;
            }
        }
    }
}
