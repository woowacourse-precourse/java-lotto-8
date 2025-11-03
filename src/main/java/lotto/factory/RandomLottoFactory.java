package lotto.factory;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.domain.LottoFactory;

import java.util.List;

public class RandomLottoFactory implements LottoFactory {

    @Override
    public Lotto create() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                Lotto.MIN_NUMBER,
                Lotto.MAX_NUMBER,
                Lotto.NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}
