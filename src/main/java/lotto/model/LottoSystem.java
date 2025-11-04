package lotto.model;

import static lotto.model.Constants.UNIT_WON;

import java.util.List;
import java.util.stream.Stream;

public class LottoSystem {


    private final NumberStrategy numberStrategy;

    public LottoSystem(NumberStrategy numberStrategy) {
        this.numberStrategy = numberStrategy;
    }

    public int buy(int purchaseAmount) {
        return purchaseAmount / UNIT_WON;
    }

    public List<Lotto> createLotto(int tickets) {
        return Stream.generate(numberStrategy::createNumber)
                .limit(tickets)
                .map(Lotto::new)
                .toList();
    }
}
