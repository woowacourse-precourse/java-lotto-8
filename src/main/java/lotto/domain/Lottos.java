package lotto.domain;

import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public int getPurchasedQuantity() {
        return lottos.size();
    }

    public int getPurchasedAmount() {
        return getPurchasedQuantity() * LottoStore.LOTTO_PRICE;
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }
}
