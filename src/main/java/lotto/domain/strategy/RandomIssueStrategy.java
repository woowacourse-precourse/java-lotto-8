package lotto.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomIssueStrategy implements IssueStrategy {

    @Override
    public List<Integer> issue() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
