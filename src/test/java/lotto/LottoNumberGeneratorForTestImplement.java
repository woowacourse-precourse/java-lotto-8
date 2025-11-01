package lotto;

import data.strategy.LottoNumberGeneratingStrategy;

import java.util.ArrayList;
import java.util.List;

public class LottoNumberGeneratorForTestImplement implements LottoNumberGeneratingStrategy {
    private final List<List<Integer>> values = new ArrayList<>();
    private int index = 0;

    LottoNumberGeneratorForTestImplement(List<List<Integer>> testLottoNumbers) {
        values.addAll(testLottoNumbers);
    }

    @Override
    public List<Integer> generate() {
        if (index >= values.size()) {
            throw new IllegalStateException("no more values");
        }
        return values.get(index++);
    }
}
