package lotto.service.strategy;

import java.util.List;

public interface LottoNumberGenerator {
    List<Integer> generate(int startInclusive, int endInclusive, int count);
}
