package lotto.util;

import static lotto.constants.LottoNumbers.COUNT;
import static lotto.constants.LottoNumbers.MAX_NUMBER;
import static lotto.constants.LottoNumbers.MIN_NUMBER;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumbersGenerator {
    public static List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, COUNT);
    }
}
