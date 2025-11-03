package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class LottoNumberGenerator {
    private static final int MIN_OF_RANDOM_NUMBERS = 1;
    private static final int MAX_OF_RANDOM_NUMBERS = 45;
    private static final int NUMBER_OF_RANDOM_NUMBERS = 6;

    public List<LottoNumber> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_OF_RANDOM_NUMBERS, MAX_OF_RANDOM_NUMBERS, NUMBER_OF_RANDOM_NUMBERS)
                .stream()
                .map(LottoNumber::from)
                .sorted()
                .toList();
    }
}
