package lotto.Model;

import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class NumberGenerator {

    private final static int START_NUMBER = 1;
    private final static int END_NUMBER = 45;
    private final static int NUMBERS_SIZE = 6;

    public static List<Integer> generateNumbers() {
        return pickUniqueNumbersInRange(START_NUMBER, END_NUMBER, NUMBERS_SIZE);
    }

}
