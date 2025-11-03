package lotto.service.generator;

import lotto.domain.lotto.Lottos;
import lotto.domain.money.Money;

public interface LottoGenerator {
    Lottos createLottos(Money money);
}
