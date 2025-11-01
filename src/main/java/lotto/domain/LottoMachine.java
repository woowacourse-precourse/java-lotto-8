package lotto.domain;

import java.util.List;
import lotto.generator.LottoGenerator;

public class LottoMachine {

    private final LottoGenerator generator;

    public LottoMachine(LottoGenerator generator) {
        this.generator = generator;
    }

    public PurchasedLottos issue(Money money) {
        int lottoCount = money.calculateLottoCount();
        List<Lotto> lottos = generator.generateMultiple(lottoCount);
        return new PurchasedLottos(lottos);
    }
}
