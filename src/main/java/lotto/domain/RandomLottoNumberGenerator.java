package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomLottoNumberGenerator implements LottoNumberGenerator {
    private static final int MIN_LOTTO_NUMBER = LottoValueConfig.MIN_NUMBER.getValue();
    private static final int MAX_LOTTO_NUMBER = LottoValueConfig.MAX_NUMBER.getValue();
    private static final int LOTTO_NUMBER_COUNT = LottoValueConfig.LOTTO_SIZE.getValue();

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, LOTTO_NUMBER_COUNT);
    }
}
