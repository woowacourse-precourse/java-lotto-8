package lotto.interfaces.adapter.inbound.retry;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class RetryExecutor {
    public void run(Runnable task, Consumer<String> consumer) {
        while (true) {
            try {
                task.run();
                return;

            }catch (IllegalArgumentException illegalArgumentException) {
                consumer.accept(illegalArgumentException.getMessage());
            }
        }
    }
    public <T> T get(Supplier<T> supplier, Consumer<String> consumer) {
        while (true) {
            try {
                return supplier.get();

            }catch (IllegalArgumentException illegalArgumentException) {
                consumer.accept(illegalArgumentException.getMessage());
            }
        }
    }
}
