package lotto.domain.service;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

import lotto.domain.model.Lotto;
import lotto.util.LottoConstants;

public class LottoGenerator {

    public Lotto generate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.LOTTO_MIN_NUMBER,
                LottoConstants.LOTTO_MAX_NUMBER,
                LottoConstants.LOTTO_NUMBER_SIZE
        );
        return new Lotto(numbers);
    }
}
