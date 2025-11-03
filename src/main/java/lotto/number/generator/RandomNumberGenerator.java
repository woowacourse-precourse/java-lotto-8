package lotto.number.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> run() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
