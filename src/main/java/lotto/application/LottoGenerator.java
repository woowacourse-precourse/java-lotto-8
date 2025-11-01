package lotto.application;

import java.util.List;
import lotto.domain.entity.Lotto;
import lotto.port.NumberGenerator;

public class LottoGenerator {
    private final NumberGenerator generator;

    public LottoGenerator(NumberGenerator generator) {
        this.generator = generator;
    }

    public Lotto generate() {
        List<Integer> numbers = generator.generate();
        return new Lotto(numbers);
    }
}
