package lotto.util;

import lotto.exception.ExceptionPrinter;
import lotto.exception.LottoException;

import java.util.function.Supplier;

public class Retryer {
    public static <T> T retryUntilSuccess(Supplier<T> task) {
        while (true) {
            try {
                return task.get();
            } catch (LottoException e) {
                ExceptionPrinter.printError(e);
            }
        }
    }
}
