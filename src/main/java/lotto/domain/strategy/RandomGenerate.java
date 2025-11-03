package lotto.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomGenerate implements NumberGenerateStrategy {

    @Override
    public List<Integer> generateNumbers() {
        return
            Randoms.pickUniqueNumbersInRange(1, 45, NumberGenerateStrategy.LOTTO_NUMBER_COUNT);
    }

    @Override
    public Integer generateNumber() {
        return Randoms.pickNumberInRange(1, 45);
    }
}
