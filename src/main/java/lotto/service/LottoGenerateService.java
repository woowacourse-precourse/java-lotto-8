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

    public LottoBundle generateLottoBundle(int count) {
        List<Lotto> lottoBundle = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottoBundle.add(new Lotto(generator.generate()));
        }
        return new LottoBundle(lottoBundle);
    }
}
