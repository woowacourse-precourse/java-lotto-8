package lotto.Model;

import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class NumberGenerator {

    public static List<Integer> generateNumbers() {
        return pickUniqueNumbersInRange(1, 45, 6);
    }

}
