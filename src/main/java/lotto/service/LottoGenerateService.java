package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoBundle;
import lotto.domain.generator.NumberGenerator;

public class LottoGenerateService {

    private final NumberGenerator generator;

    public LottoGenerateService(NumberGenerator generator) {
        this.generator = generator;
    }

    public LottoBundle generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(generator.generate()));
        }
        return new LottoBundle(lottos);
    }
}
