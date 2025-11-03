package lotto.Service;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoGenerator {
    public static List<Integer> randomNumsGenerator() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
