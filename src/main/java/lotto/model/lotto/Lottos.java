package lotto.model.lotto;

import java.util.List;

public class Lottos {
    private List<Lotto> lottoRepository;

    public Lottos(List<Lotto> lottoRepository) {
        this.lottoRepository = lottoRepository;
    }

    public List<Lotto> getLottoRepository() {
        return lottoRepository;
    }
}
