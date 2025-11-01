package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public interface LottoNumberGenerator {

    default List<LottoNumber> generate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LottoNumber.MIN_LOTTO_NUMBER,
                LottoNumber.MAX_LOTTO_NUMBER, Lotto.LOTTO_SIZE);
        return numbers.stream().map(LottoNumber::new).toList();
    }
}
