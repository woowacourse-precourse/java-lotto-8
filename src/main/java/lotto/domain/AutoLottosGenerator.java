package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.constant.LottoRules;

import java.util.List;

public class AutoLottosGenerator implements LottosGenerator {
    private static final int START_INCLUSIVE = 0;

    @Override
    public Lottos generate(Money money) {
        Lottos lottos = Lottos.empty();
        for (int count = START_INCLUSIVE; count < money.countOfBuyLotto(); count++) {
            Lotto lotto = Lotto.of(generateAutoNumbers());
            lottos = lottos.add(lotto);
        }
        return lottos;
    }

    private List<Integer> generateAutoNumbers() {
        return Randoms.pickUniqueNumbersInRange(
                LottoRules.MIN_NUMBER,
                LottoRules.MAX_NUMBER,
                LottoRules.LOTTO_NUMBER_SIZE
        );
    }
}
