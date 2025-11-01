package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    private final NumberGenerator numberGenerator;

    public LottoMachine(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public List<Lotto> buyLottos(Money money) {
        int quantity = money.getLottoQuantity();
        List<Lotto> purchasedLottos = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            purchasedLottos.add(generateLotto());
        }
        return purchasedLottos;
    }

    private Lotto generateLotto() {
        List<Integer> numbers = numberGenerator.generateUnique();
        return new Lotto(numbers);
    }
}
