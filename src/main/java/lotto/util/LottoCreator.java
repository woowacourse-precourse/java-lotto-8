package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.List;

public class LottoCreator {

    private static List<Integer> getRottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    public static void getPlayerLottos(List<Lotto> lottos, int count) {
        for (int i = 0; i < count; i++) {
            Lotto lotto = new Lotto(getRottoNumbers());
            lottos.add(lotto);
        }
    }
}
