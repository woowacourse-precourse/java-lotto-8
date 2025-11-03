package lotto.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.util.constant.LottoConstant;

public class RandomIssueStrategy implements IssueStrategy {

    @Override
    public List<Integer> issue() {
        return Randoms.pickUniqueNumbersInRange(
                LottoConstant.MINIMUM_LOTTO_NUMBER,
                LottoConstant.MAXIMUM_LOTTO_NUMBER,
                LottoConstant.LOTTO_NUMBER_COUNT
        );
    }
}
