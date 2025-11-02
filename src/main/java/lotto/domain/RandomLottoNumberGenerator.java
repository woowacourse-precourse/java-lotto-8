package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.config.LottoConfig;

public class RandomLottoNumberGenerator implements LottoNumberGenerator {
    private static final int MIN_LOTTO_NUMBER = LottoConfig.MIN_NUMBER.getValue();
    private static final int MAX_LOTTO_NUMBER = LottoConfig.MAX_NUMBER.getValue();
    private static final int LOTTO_NUMBER_COUNT = LottoConfig.LOTTO_SIZE.getValue();

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, LOTTO_NUMBER_COUNT);
    }
}
