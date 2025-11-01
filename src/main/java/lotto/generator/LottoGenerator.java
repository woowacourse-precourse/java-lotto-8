package lotto.generator;

import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.Lotto;

public interface LottoGenerator {

    Lotto generate();

    default List<Lotto> generateMultiple(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generate())
                .toList();
    }
}
