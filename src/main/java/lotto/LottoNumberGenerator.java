package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public interface LottoNumberGenerator {

    default List<LottoNumber> generate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LottoNumber.MIN_LOTTO_NUMBER,
                LottoNumber.MAX_LOTTO_NUMBER, 6);
        return numbers.stream().map(LottoNumber::new).toList();
    }
}
