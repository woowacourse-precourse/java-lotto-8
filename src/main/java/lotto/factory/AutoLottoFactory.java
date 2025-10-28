package lotto.factory;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

import lotto.domain.Lotto;

public class AutoLottoFactory implements LottoFactory {

    @Override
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
