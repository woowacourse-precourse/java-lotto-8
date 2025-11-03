package lotto;

import java.util.Collections;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;

    Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }
}
