package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;

public class LottoStore {

    public static final int LOTTO_PRICE = 1000;

    public List<Lotto> purchaseLottos(int purchaseAmount) {
        int count = calculateLottoCount(purchaseAmount);
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createLotto());
        }
        return lottos;
    }

    private int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                Lotto.MIN_LOTTO_NUMBER,
                Lotto.MAX_LOTTO_NUMBER,
                Lotto.LOTTO_SIZE
        );
        return new Lotto(new ArrayList<>(numbers));
    }
}