package lotto;

@FunctionalInterface
interface ThrowingSupplier<T> {
    T get();
}
