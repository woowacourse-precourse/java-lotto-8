package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.exception.InvalidLottoSizeException;
import lotto.exception.LottoNumberOutOfRangeException;

public class LottoFactory {

    private final LottoNumberGenerator generator;

    public LottoFactory(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    public Lottos createAuto(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createAuto());
        }
        return new Lottos(lottos);
    }

    public Lotto createAuto() {
        try {
            return new Lotto(generator.generate());
        } catch (InvalidLottoSizeException | LottoNumberOutOfRangeException e) {
            throw new IllegalStateException(e);
        }
    }
}
