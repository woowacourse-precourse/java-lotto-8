package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Set;
import java.util.stream.Collectors;

public class NumberGenerator {
    public Set<Integer> generateSix() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6)
                .stream().collect(Collectors.toSet());
    }
}
