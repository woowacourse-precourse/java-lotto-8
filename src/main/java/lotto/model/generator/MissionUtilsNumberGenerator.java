package lotto.model.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class MissionUtilsNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> generate6() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}

