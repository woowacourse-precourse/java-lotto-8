package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LotteryMachine {
    public Lotto generateTicket() {
        List<Integer> picked = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        Collections.sort(picked);
        return new Lotto(picked);
    }
}
