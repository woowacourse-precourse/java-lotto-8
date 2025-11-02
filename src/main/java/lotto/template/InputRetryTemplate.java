package lotto.template;

import java.util.function.Supplier;

public class InputRetryTemplate {

    private InputRetryTemplate() {
    }

    public static <T> T retryInput(Supplier<T> supplier) {

        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.print(e.getMessage() + "\n");
            }
        }
    }

}
