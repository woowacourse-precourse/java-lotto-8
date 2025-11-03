package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.constant.Numbers;

public class LottoGenerator {
    public List<Integer> generateLotto() {
        return Randoms.pickUniqueNumbersInRange(
                Numbers.MIN_NUMBER, Numbers.MAX_NUMBER, Numbers.LOTTO_NUMBERS_COUNT
            ).stream()
            .sorted()
            .toList();
    }
}
