package lotto.Service;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

public class LottoGenerator {
    public static List<Integer> randomNumsGenerator() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
