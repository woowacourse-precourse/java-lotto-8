package lotto.domain.generator;

import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;

public class FixedLottoGenerator implements LottoGenerator {
    @Override
    public List<Lotto> generate(int lottoCount) {
        return null;
    }

    public List<Lotto> generateLottos(List<Integer>... numbersArray) {
        return Arrays.stream(numbersArray)
                .map(Lotto::from)
                .toList();
    }
}
