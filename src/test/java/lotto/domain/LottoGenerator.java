package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private final Money money;

    public LottoGenerator(Money money) {
        this.money = money;
    }

    public List<Lotto> generateLottos() {
        int count = money.getAmount() / 1000;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(generateRandomLotto());
        }

        return lottos;
    }

    private Lotto generateRandomLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
    }
}
