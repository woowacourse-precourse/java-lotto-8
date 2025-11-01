package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class NumberGenerator {
    private static final int START_NUMBER = 1;
    private static final int LAST_NUMBER = 45;
    private static final int PICK_COUNT = 6;

    public static Lotto generateRandomNumbers() {
        return Lotto.from(Randoms.pickUniqueNumbersInRange(START_NUMBER, LAST_NUMBER, PICK_COUNT));
    }
}
