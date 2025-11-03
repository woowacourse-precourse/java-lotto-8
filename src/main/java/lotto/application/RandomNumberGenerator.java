package lotto.application;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

import static lotto.support.Constants.*;

public class RandomNumberGenerator implements NumberGenerator {

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
    }
}
