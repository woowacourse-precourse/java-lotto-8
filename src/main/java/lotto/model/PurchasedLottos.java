package lotto.model;

import java.util.List;
import lotto.common.exception.ErrorMessage;

public class PurchasedLottos {
    private final List<Lotto> lottos;

    public PurchasedLottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = List.copyOf(lottos);
    }

    public int size() {
        return lottos.size();
    }

    public List<Lotto> asList() {
        return lottos;
    }

    private void validate(List<Lotto> lottos) {
        if (isEmptyList(lottos)) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_PURCHASED_LIST.message());
        }
    }

    private boolean isEmptyList(List<Lotto> lottos) {
        return lottos == null || lottos.isEmpty();
    }
}
