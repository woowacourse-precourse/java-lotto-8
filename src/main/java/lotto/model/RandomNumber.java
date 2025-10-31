package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumber implements NumberStrategy {

    @Override
    public List<Integer> createNumber() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
