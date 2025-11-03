package lotto.generator;

import java.util.List;
import lotto.domain.Lotto;

class FixedLottoGenerator implements LottoGenerator {

    private final Lotto fixedLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Override
    public Lotto generate() {
        return fixedLotto;
    }
}
