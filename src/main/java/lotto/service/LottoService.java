package lotto.service;

import lotto.domain.*;
import lotto.domain.generator.LottoGenerator;

import java.util.List;

public class LottoService {
    private final LottoGenerator generator;

    public LottoService(LottoGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> generateLottos(int lottoCount) {
        return generator.generate(lottoCount);
    }

    public LottoResult draw(List<Lotto> lottos, WinningNumbers winningNumbers, Money money) {
        return new LottoResult(lottos, winningNumbers, money);
    }
}
