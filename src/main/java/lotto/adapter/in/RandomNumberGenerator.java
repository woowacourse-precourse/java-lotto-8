package lotto.adapter.in;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.application.required.NumberGenerator;

import java.util.List;

import static lotto.domain.LottoConstants.LOTTO_LAST_NUMBER;
import static lotto.domain.LottoConstants.LOTTO_START_NUMBER;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_START_NUMBER, LOTTO_LAST_NUMBER, 6);
    }
}
