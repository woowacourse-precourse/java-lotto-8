package lotto.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RandomNumberGenerator implements NumberGenerator {
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_SIZE = 6;

    public RandomNumberGenerator() {
    }

    @Override
    public List<Integer> generate() {
        List<Integer> picked = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN,
                LOTTO_NUMBER_MAX,
                LOTTO_NUMBER_SIZE
        );
        List<Integer> numbers = new ArrayList<>(picked);
        numbers.sort(Comparator.naturalOrder());
        return Collections.unmodifiableList(numbers);
    }
}
