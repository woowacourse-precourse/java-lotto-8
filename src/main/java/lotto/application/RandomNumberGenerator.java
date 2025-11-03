package lotto.application;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class RandomNumberGenerator implements NumberGenerator {

    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int SIZE = 6;

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN, MAX, SIZE);
    }
}
