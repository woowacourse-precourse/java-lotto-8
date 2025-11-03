package lotto.lotto.entity;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LottoPurchaseResult {
    private final List<Lotto> lottos;

    private LottoPurchaseResult(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public static LottoPurchaseResult of(List<Lotto> lottos) {
        return new LottoPurchaseResult(lottos);
    }

    @Override
    public String toString() {
        return lottos.size() + "개를 구매했습니다.\n" +
                lottos.stream()
                        .map(Lotto::toString)
                        .collect(Collectors.joining("\n"));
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
