package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;

public final class LottoGenerator {
    public Lotto create() {
        return new Lotto(new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
    }
}