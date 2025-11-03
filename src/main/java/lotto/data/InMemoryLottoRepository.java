package lotto.data;

import lotto.domain.Lottos;
import lotto.domain.repository.LottoRepository;

public class InMemoryLottoRepository implements LottoRepository {

    private static Lottos lottos;

    @Override
    public Lottos save(Lottos lottos) {
        InMemoryLottoRepository.lottos = lottos;

        return lottos;
    }

    @Override
    public Lottos find() {
        return lottos;
    }
}
