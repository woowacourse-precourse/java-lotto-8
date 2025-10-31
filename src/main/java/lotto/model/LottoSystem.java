package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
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

    public List<Lotto> makeLotto(int tickets) {
        List<Lotto> myLottos = new ArrayList<>();

        for (int i = 0; i < tickets; i++) {
            List<Integer> numbers = numberStrategy.createNumber();
            myLottos.add(new Lotto(numbers));
        }

        return myLottos;
    }
}
