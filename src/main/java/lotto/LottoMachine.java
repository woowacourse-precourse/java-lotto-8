package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Config;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    public List<Lotto> generateLottos(int purchaseAmount) {
        int count = getLottoCount(purchaseAmount);
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(generateSingleLotto());
        }
        return lottos;
    }

    private Lotto generateSingleLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                Config.LOTTO_MIN_NUMBER,
                Config.LOTTO_MAX_NUMBER,
                Config.LOTTO_SIZE
        );
        return new Lotto(numbers);
    }

    public int getLottoCount(int purchaseAmount) {
        return purchaseAmount / Config.LOTTO_PRICE;
    }
}