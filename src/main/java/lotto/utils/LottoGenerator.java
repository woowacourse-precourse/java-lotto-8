package lotto.utils;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private LottoGenerator() {}

    public static List<Lotto> createLottos(int lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for(int i = 0; i < lottoCount; i++) {
            Lotto lotto = generateSingleLotto();
            lotto.sort();
            lottos.add(lotto);
        }

        return lottos;
    }

    private static Lotto generateSingleLotto() {
        return new Lotto(new ArrayList<>(Randoms.pickUniqueNumbersInRange(1,45,6)));
    }
}
