package lotto.ui.input;

import java.util.List;
import java.util.function.Supplier;

public abstract class AbstractInputRetryTemplate<T> {

    public final T executeWithRetry(Supplier<String> inputSupplier) {
        while (true) {
            try {
                String userInput = inputSupplier.get();
                return doExecute(userInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            }
        }
    }

    public final T executeWithRetry(Supplier<String> inputSupplier, List<Integer> numbers) {
        while (true) {
            try {
                String userInput = inputSupplier.get();
                return doExecute(userInput, numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    protected abstract T doExecute(String userInput) throws IllegalArgumentException;

    protected abstract T doExecute(String userInput, List<Integer> numbers) throws IllegalArgumentException;
}