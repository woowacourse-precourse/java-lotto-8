package lotto.model;

import java.util.ArrayList;
import java.util.List;

public class LottoSystem {
    private final NumberStrategy numberStrategy;

    public LottoSystem(NumberStrategy numberStrategy) {
        this.numberStrategy = numberStrategy;
    }

    public int buy(int purchaseAmount) {
        return purchaseAmount / 1_000;
    }

    public List<Lotto> createLotto(int tickets) {
        List<Lotto> lottoBundle = new ArrayList<>();

        for (int i = 0; i < tickets; i++) {
            List<Integer> numbers = numberStrategy.createNumber();
            lottoBundle.add(new Lotto(numbers));
        }

        return lottoBundle;
    }
}
