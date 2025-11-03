package lotto.model;

import java.util.ArrayList;
import java.util.List;
import lotto.generator.LottoGenerator;

public class LottoService {

    public static final int LOTTO_PRICE = 1000;
    private final LottoGenerator lottoGenerator;

    public LottoService(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public Lottos purchaseLottos(Money money) {
        List<Lotto> lottos = new ArrayList<>();
        Cash cash = money.toCash();
        while (cash.canPurchase(LOTTO_PRICE)) {
            lottos.add(generateLotto());
            cash.spend(LOTTO_PRICE);
        }
        return new Lottos(lottos);
    }

    public Lotto generateLotto() {
        return lottoGenerator.generate();
    }
}