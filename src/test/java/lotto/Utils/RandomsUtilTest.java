package lotto.Utils;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RandomsUtilTest {
    RandomsUtil randoms = new RandomsUtil();

    private final int TEST_ITERATIONS = 1000;
    private final int MIN = 1;
    private final int MAX = 45;
    private final int COUNT = 6;

    @Test
    @DisplayName("생성된 번호 목록은 개수, 범위, 중복성 조건을 만족해야 한다.")
    void RandomsUtil_pickUniqueNumbersInRangeTest() {
        for (int i = 0; i < TEST_ITERATIONS; i++) {
            List<Integer> numbers = randoms.pickUniqueNumbersInRange(MIN, MAX, COUNT);

            assert (numbers.stream()
                .allMatch(num -> num >= MIN && num <= MAX)
            );
            assert (numbers.size() == COUNT);
            assert (numbers.stream()
                .distinct()
                .count() == COUNT
            );
        }
    }
}
