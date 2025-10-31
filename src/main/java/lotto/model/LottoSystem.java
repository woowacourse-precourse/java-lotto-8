package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoSystem {

    public int buy(int purchaseAmount) {
        return purchaseAmount / 1_000;
    }

    public List<Lotto> makeLotto(int tickets) {
        List<Lotto> myLottos = new ArrayList<>();

        for (int i = 0; i < tickets; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            myLottos.add(new Lotto(numbers));
        }

        return myLottos;
    }
}
