package lotto.common.util;

import static lotto.common.constants.LottoConstant.RANDOM_COUNT;
import static lotto.common.constants.LottoConstant.RANDOM_END_INCLUSIVE;
import static lotto.common.constants.LottoConstant.RANDOM_START_INCLUSIVE;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumbersGeneratorImpl implements RandomNumbersGenerator {

    @Override
    public List<Integer> pick() {
        return Randoms.pickUniqueNumbersInRange(RANDOM_START_INCLUSIVE, RANDOM_END_INCLUSIVE, RANDOM_COUNT);
    }
}
