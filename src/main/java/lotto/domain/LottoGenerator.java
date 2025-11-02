package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public final class LottoGenerator {
    private static final int LOTTO_COUNT = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private LottoGenerator() {}

    public static List<Lotto> generate(PurchaseAmount amount) {
        int count = amount.ticketCount();
        List<Lotto> tickets = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_COUNT);
            tickets.add(new Lotto(numbers));
        }

        return tickets;
    }
}