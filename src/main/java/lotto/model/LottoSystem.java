package lotto.model;

import java.util.List;
import java.util.stream.Stream;

public class LottoSystem {
    private final NumberStrategy numberStrategy;

    public LottoSystem(NumberStrategy numberStrategy) {
        this.numberStrategy = numberStrategy;
    }

    public int buy(int purchaseAmount) {
        return purchaseAmount / 1_000;
    }

    public List<Lotto> createLotto(int tickets) {
        return Stream.generate(numberStrategy::createNumber)
                .limit(tickets)
                .map(Lotto::new)
                .distinct()
                .sorted()
                .toList();
    }
}
