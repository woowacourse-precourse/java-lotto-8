package lotto.domain;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.port.NumberGenerator;

public class PurchasedLottos {
    private final List<Lotto> lottos;

    public PurchasedLottos(List<Lotto> lottos) {
        Objects.requireNonNull(lottos);
        this.lottos = Collections.unmodifiableList(lottos);
    }

    public static PurchasedLottos buy(int count, NumberGenerator generator) {
        List<Lotto> created = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generator.generate()))
                .collect(Collectors.toList());

        return new PurchasedLottos(created);
    }

    public int size() {
        return lottos.size();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
}
