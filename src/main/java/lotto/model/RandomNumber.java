package lotto.model;

import static lotto.model.Constants.LOTTO_END;
import static lotto.model.Constants.LOTTO_LIMIT_COUNT;
import static lotto.model.Constants.LOTTO_START;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumber implements NumberStrategy {

    @Override
    public List<Integer> createNumber() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_START, LOTTO_END, LOTTO_LIMIT_COUNT);
    }
}
