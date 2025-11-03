package lotto.infra;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.NumberGenerator;

import java.util.List;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> generate6() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
