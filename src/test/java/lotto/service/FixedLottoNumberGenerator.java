package lotto.service;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;

public class FixedLottoNumberGenerator implements LottoNumberGenerator{

    @Override
    public Lottos generate(PurchaseAmount purchaseAmount) {
        return new Lottos(List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6))));
    }
}
