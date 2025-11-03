package lotto.utils;

import java.util.function.Supplier;

public final class RetryHandler {
    public static <T> T retry(Supplier<T> supplier) {
        return againSupplier(supplier);
    }

    private static <T> T againSupplier(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return againSupplier(supplier);
        }
    }
}
