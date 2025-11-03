package lotto.view.failHandler;

import java.util.function.Supplier;

public class FailLooper implements FailHandler{

    private static final String ERROR_PREFIX = "[ERROR] ";

    @Override
    public <T> T handle(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            }catch (IllegalArgumentException ignored){
                System.out.println(ERROR_PREFIX + ignored.getMessage() + "\n");
            }
        }
    }
}
