package lotto.factory;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.domain.LottoGameRules;
import lotto.domain.LottoFactory;

import java.util.List;

public class RandomLottoFactory implements LottoFactory {

    @Override
    public Lotto create() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoGameRules.MIN_NUMBER,
                LottoGameRules.MAX_NUMBER,
                LottoGameRules.NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}
