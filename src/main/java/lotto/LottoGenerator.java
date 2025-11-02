package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    public Lottos generateLottos(PurchaseAmount amount) {
        int lottoCount = amount.calculateLottoCount();
        List<Lotto> lottoList = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            lottoList.add(generateLottoNumber());
        }

        return new Lottos(lottoList);
    }

    public Lotto generateLottoNumber() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(Constants.MIN_LOTTO_NUMBER, Constants.MAX_LOTTO_NUMBER, Constants.LOTTO_NUMBERS_SIZE));
    }
}
