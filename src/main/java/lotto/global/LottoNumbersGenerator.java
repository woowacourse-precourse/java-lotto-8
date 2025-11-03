package lotto.global;

import static lotto.global.Constants.LOTTO_LOWER_BOUND;
import static lotto.global.Constants.LOTTO_UPPER_BOUND;
import static lotto.global.Constants.NUMBERS_COUNT;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class LottoNumbersGenerator {

    public static List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_LOWER_BOUND, LOTTO_UPPER_BOUND, NUMBERS_COUNT);
    }
}
