package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoSystem {
    private List<Lotto> lottos = new ArrayList<>();

    public int buy(int purchaseAmount) {
        return purchaseAmount / 1_000;
    }

    public List<List<Integer>> getLottos() {
        List<List<Integer>> myLottos = new ArrayList<>();
        for (Lotto lotto : lottos) {
            myLottos.add(lotto.getNumbers());
        }
        return myLottos;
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
