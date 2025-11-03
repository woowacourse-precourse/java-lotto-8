package lotto.domain.repository;

import lotto.domain.Lottos;

public interface LottoRepository {
    Lottos save(Lottos lottos);

    Lottos find();
}
