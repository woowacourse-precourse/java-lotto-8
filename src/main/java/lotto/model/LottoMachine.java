package lotto.model;

import java.util.ArrayList;
import java.util.List;
import lotto.model.generator.NumberGenerator;

public class LottoMachine {
    private final NumberGenerator generator;

    public LottoMachine(NumberGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> buy(int count) {
        List<Lotto> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.add(new Lotto(generator.generate6()));
        }
        return result;
    }
}

