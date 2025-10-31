package lotto.application.port.outbound;

import lotto.application.exception.ProviderException;

import java.util.Optional;

public interface Provider<T> {
    void save(T T);
    Optional<T> get();
    default T getOrElseThrow() {
        return get().orElseThrow(ProviderException::new);
    }
}
