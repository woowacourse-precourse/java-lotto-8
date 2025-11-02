package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public final class LottoIssuer {
    private static final int UNIT_PRICE = 1000;

    private LottoIssuer() {}

    public static List<Lotto> issueTickets(final int amount, final NumberGenerator generator) {
        validateAmount(amount);
        if (generator == null) {
            throw new IllegalArgumentException("[ERROR] 번호 생성기가 필요합니다.");
        }
        int count = amount / UNIT_PRICE;
        List<Lotto> tickets = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(generator.next6()));
        }
        return List.copyOf(tickets);
    }

    private static void validateAmount(final int amount) {
        if (amount < UNIT_PRICE) {
            throw new IllegalArgumentException("[ERROR] 최소 구입 금액은 1,000원입니다.");
        }
        if (amount % UNIT_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
