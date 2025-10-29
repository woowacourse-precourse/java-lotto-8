package lotto.service;

import java.util.List;
import lotto.domain.Lotto;

public class FixedLottoNumberGenerator implements LottoNumberGenerator{

    @Override
    public Lotto generate() {
        return new Lotto(List.of(1, 2, 3, 4, 5, 6));
    }
}
