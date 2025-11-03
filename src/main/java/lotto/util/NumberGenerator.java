package lotto.util;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class NumberGenerator {
    private final static int START_RANDOM_NUMBER = 45;
    private final static int END_RANDOM_NUMBER = 1;
    private final static int NUMBER_LEN = 6;

    private NumberGenerator() {}

    public static List<Integer> getRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(START_RANDOM_NUMBER, END_RANDOM_NUMBER, NUMBER_LEN);
    }
}
