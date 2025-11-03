package lotto.view.failHandler;

import java.util.function.Supplier;

@FunctionalInterface
public interface FailHandler  {

    <T> T handle(Supplier<T> supplier);

}
