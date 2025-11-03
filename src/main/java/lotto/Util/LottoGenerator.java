package lotto.Util;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.Lottos;
import lotto.domain.PurchaseAmount;
import camp.nextstep.edu.missionutils.Randoms;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_PRICE = 1000;

    public static Lottos generate(PurchaseAmount purchaseAmount) {
        int lottoCount = purchaseAmount.getLottoCount(LOTTO_PRICE);

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> lottoNumber = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(lottoNumber);
            lottos.add(new Lotto(lottoNumber));
        }

        OutputView.printLottos(lottoCount, lottos);
        return new Lottos(lottos);
    }
}
