package lotto.domain;

import java.util.List;
import java.util.stream.IntStream;

public class Lottos {
    private final List<Lotto> lottos;

    private Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public static Lottos from(List<Lotto> lottos) {
        return new Lottos(lottos);
    }

    public static Lottos generateRandomLottos(PurchaseAmount purchaseAmount) {
        int purchasedLottoCount = purchaseAmount.purchasedLottoCount();
        List<Lotto> lottos = IntStream.range(0, purchasedLottoCount)
                .mapToObj(i -> Lotto.generateRandomLotto())
                .toList();

        return from(lottos);
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }
}
