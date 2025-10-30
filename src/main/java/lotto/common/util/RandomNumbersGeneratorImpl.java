package lotto.common.util;

import static lotto.common.constants.LottoConstant.LOTTO_MIN_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_MAX_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_SIZE;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public final class RandomNumbersGeneratorImpl implements RandomNumbersGenerator {

    @Override
    public List<Integer> pick() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER, LOTTO_SIZE);
    }
}
