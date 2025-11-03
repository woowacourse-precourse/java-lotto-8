package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class LottoGenerator {
    int min = 1;
    int max = 45;
    int size = 6;

    public Lotto generate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(min, max, size);
        return new Lotto(numbers);
    }
}
