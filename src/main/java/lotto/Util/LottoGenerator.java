package lotto.Util;

import lotto.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_PRICE = 1000;

    public static Lottos generate(PurchaseAmount purchaseAmount) {
        int lottoCount = purchaseAmount.getLottoCount(LOTTO_PRICE);

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0 ; i < lottoCount ; i++) {
            List<Integer> lottoNumber = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(lottoNumber));
        }

        return new Lottos(lottos);
    }
}
