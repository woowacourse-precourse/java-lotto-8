package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Ranking;
import lotto.domain.WinningLotto;

public class LottoService {

    private static final int UNIT = 1000;

    public Lottos buy(int money) {
        int count = money / UNIT;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createRandomLotto());
        }
        return new Lottos(lottos);
    }

    private Lotto createRandomLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }

    public Ranking calculate(Lottos lottos, WinningLotto winningLotto, int money) {
        Ranking ranking = new Ranking(money);
        for (Lotto lotto : lottos.getLottos()) {
            Rank rank = winningLotto.match(lotto);
            ranking.add(rank);
        }
        return ranking;
    }

}
