package lotto.lotto.entity;

import java.util.List;
import java.util.Objects;

public class LottoPurchaseResult {
    private final List<Lotto> lottos;

    private LottoPurchaseResult(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public static LottoPurchaseResult of(List<Lotto> lottos) {
        return new LottoPurchaseResult(lottos);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LottoPurchaseResult that = (LottoPurchaseResult) o;
        return Objects.equals(lottos, that.lottos);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(lottos);
    }
}
