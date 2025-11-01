package lotto.model;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;
    private final LottoNumberGenerator lottoNumberGenerator = new LottoNumberGenerator();

    public Lottos(int count) {
        this.lottos = lottoNumberGenerator.generator(count);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
}
