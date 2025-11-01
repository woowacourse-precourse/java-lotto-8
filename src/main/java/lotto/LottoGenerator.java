package lotto;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoGenerator {
    public Lotto generateLottoNumber() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }
}
