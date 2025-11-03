package lotto;

import java.util.List;

public class LottoGenerator {
    public Lotto generate() {
        List<Integer> numbers = camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange(1,45,6);

        return new Lotto(numbers);
    }
}
