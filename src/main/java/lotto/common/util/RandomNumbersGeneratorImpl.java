package lotto.common.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumbersGeneratorImpl implements RandomNumbersGenerator {

    @Override
    public List<Integer> pick() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
