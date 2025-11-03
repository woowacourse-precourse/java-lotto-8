package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class LottoPublisher {
    public static Lotto publish() {
        final int startNumber = 1;
        final int endNumber = 45;
        final int count = 6;

        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(startNumber, endNumber, count)
                .stream()
                .sorted()
                .toList();
        return new Lotto(numbers);
    }
}
