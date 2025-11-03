package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public List<Lotto> newLotto(int amount) {
        List<Lotto> lottos = new ArrayList<Lotto>();
        for (int i = 0; i < amount; i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return lottos;
    }

    public int moneyToLottoAmount(int money) {
        if (!isInThousands(money)) {
            throw new IllegalArgumentException();
        }
        return money / 1000;
    }

    private boolean isInThousands(int money) {
        return (money % 1000 == 0);
    }

    public Lotto winningLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public int bonusNumber(int bonus) {
        return bonus;
    }
}
