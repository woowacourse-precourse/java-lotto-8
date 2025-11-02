package lotto.service;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.strategy.NumberGenerator;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;
    private final NumberGenerator numberGenerator;

    public LottoService(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public Lottos purchaseLottos(int purchaseMoney) {
        int purchaseCount = purchaseMoney / LOTTO_PRICE;

        List<Lotto> lottoList = Stream.generate(numberGenerator::generate)
                .limit(purchaseCount)
                .map(Lotto::new)
                .toList();

        return new Lottos(lottoList);
    }
    
}
