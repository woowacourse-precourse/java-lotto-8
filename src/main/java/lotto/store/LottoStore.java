package lotto.store;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

public final class LottoStore {
    private LottoStore() {}

    public static List<Lotto> buy(int money) {
        int count = money / 1000;
        return createTickets(count);
    }

    private static List<Lotto> createTickets(int count) {
        List<Lotto> tickets = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            // Lotto 생성자에서 정렬하므로 여기서는 정렬 불필요
            tickets.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return tickets;
    }
}
