package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;

public class LottoGenerator {

    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private static final int LOTTO_SIZE = 6;

    public static List<Lotto> generate(long numberOfLottos) {
        List<Lotto> lottoList = new ArrayList<>();

        for (int i = 0; i < numberOfLottos; i++) {
            lottoList.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return lottoList;
    }

    private LottoGenerator() {
    }
}
