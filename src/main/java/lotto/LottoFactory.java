package lotto;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoFactory {

    public List<Lotto> printLotto(int amount) {
        List<Lotto> lotto = new ArrayList<>();
        for(int i = 0; i < amount; i++){
            lotto.add(generateLotto());
        }
        return lotto;
    }

    private Lotto generateLotto() {
        return Lotto.of(Randoms.pickUniqueNumbersInRange(1,45,6));
    }
}
