package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

public class RandomGenerate implements LottoGenerateStrategy {

    @Override
    public Lotto generateLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }
}
