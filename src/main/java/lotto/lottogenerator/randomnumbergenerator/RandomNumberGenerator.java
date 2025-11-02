package lotto.lottogenerator.randomnumbergenerator;

import java.util.List;

public interface RandomNumberGenerator {
    List<Integer> generateUniqueNumbersInRangeWithCount(int start, int end, int count);
}
