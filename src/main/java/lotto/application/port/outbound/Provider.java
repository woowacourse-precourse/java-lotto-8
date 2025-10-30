package lotto.application.port.outbound;

public interface Provider<T> {
    void save(T T);
    T get();
}
