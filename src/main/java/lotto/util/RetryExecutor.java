package lotto.util;

import java.util.function.Supplier;

public class RetryExecutor {
    public static <T> T run(Supplier<T> task) {
        while (true) {
            try {
                return task.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
