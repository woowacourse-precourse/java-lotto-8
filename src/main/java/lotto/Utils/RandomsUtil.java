package lotto.Utils;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomsUtil {
    public List<Integer> pickUniqueNumbersInRange(int min, int max, int count) {
        return Randoms.pickUniqueNumbersInRange(min, max, count);
    }
}
