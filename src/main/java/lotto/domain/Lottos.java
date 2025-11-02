package lotto.domain;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class Lottos{

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public int size() {
        return lottos.size();
    }

    public void forEach(Consumer<Lotto> consumer) {
        lottos.forEach(consumer);
    }

    public Stream<String> toFormattedStream(Function<Lotto, String> function) {
        return lottos.stream().map(function);
    }
}
