package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.Lotto;

public final class LottoGenerator {
    public Lotto generate() {
        List<Integer> nums = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(nums);
    }
}
