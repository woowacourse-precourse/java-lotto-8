package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;                    // 👈 제공 Lotto 사용

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    public List<Lotto> generateByCount(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return tickets;
    }
}
