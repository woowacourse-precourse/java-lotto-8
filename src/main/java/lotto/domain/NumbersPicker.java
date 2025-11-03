package lotto.domain;

import java.util.List;

public interface NumbersPicker {
    List<Integer> pickUniqueNumbersInRange(int startInclusive, int endInclusive, int count);
}
