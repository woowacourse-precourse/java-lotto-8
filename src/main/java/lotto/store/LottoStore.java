package lotto.store;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LottoStore {

    private LottoStore() {
    }

    public static List<Lotto> buy(int money) {
        int count = money / 1000;
        return createTickets(count);
    }

    private static List<Lotto> createTickets(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> picked = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(picked);
            tickets.add(new Lotto(picked));
        }
        return tickets;
    }
}
