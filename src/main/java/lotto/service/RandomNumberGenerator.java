package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.Lotto;
import lotto.util.LottoNumberValidator;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> generateNumbers() {
        return Randoms.pickUniqueNumbersInRange(
                LottoNumberValidator.MIN_LOTTO_NUMBER,
                LottoNumberValidator.MAX_LOTTO_NUMBER,
                Lotto.LOTTO_SIZE
        );
    }

}
