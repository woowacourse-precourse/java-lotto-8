package lotto.infra;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.NumberGenerator;

public class RandomNumberGenerator implements NumberGenerator {

    @Override
    public List<Integer> generateNonDuplicated(int min, int max, int count) {
        return Randoms.pickUniqueNumbersInRange(min, max, count);
    }
}
