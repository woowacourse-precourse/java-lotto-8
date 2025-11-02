package lotto.common;

import java.util.function.Supplier;

public final class InputHandler {

    private InputHandler() {}

    public static <T> T retryUntilValid(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }


}
