package lotto.utils;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoConfig;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private LottoGenerator() {}

    public static List<Lotto> createLottos(int lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for(int i = 0; i < lottoCount; i++) {
            Lotto lotto = generateSingleLotto();
            lottos.add(lotto);
        }

        return lottos;
    }

    private static Lotto generateSingleLotto() {
        return new Lotto(new ArrayList<>(Randoms.pickUniqueNumbersInRange(
                LottoConfig.MIN_LOTTO_NUMBER,
                LottoConfig.MAX_LOTTO_NUMBER,
                LottoConfig.LOTTO_NUMBER_COUNT
        )));
    }
}
