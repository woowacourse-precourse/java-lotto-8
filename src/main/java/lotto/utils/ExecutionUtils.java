package lotto.utils;

import lotto.ConsoleWriter;

import java.util.function.Supplier;

public final class ExecutionUtils {
    private ExecutionUtils() {}

    public static <R> R retryIfArgumentExceptionOccurred(Supplier<R> supplier) {
        try {
            return supplier.get();
        } catch (IllegalArgumentException e) {
            ConsoleWriter.printException(e);
            return retryIfArgumentExceptionOccurred(supplier);
        }
    }
}
