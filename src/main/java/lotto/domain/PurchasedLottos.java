package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class PurchasedLottos {

    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private final List<Lotto> lottos = new ArrayList<>();


    public PurchasedLottos(PurchaseAmount purchaseAmount) {
        generateLottos(purchaseAmount.getLottoCount());
    }

    private void generateLottos(int lottoCount) {
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX,
                    LOTTO_NUMBER_COUNT));
            numbers.sort(Integer::compareTo);
            lottos.add(new Lotto(numbers));
        }
    }


    public List<Lotto> getPurchasedLottos() {
        return lottos;
    }
}
