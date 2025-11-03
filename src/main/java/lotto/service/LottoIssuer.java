package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public final class LottoIssuer {

    private static final int UNIT_PRICE = 1000;

    private LottoIssuer() {
    }

    public static List<Lotto> issueTickets(final int amount, final NumberGenerator generator) {
        PurchaseAmountValidator.validateInt(amount);
        int count = amount / UNIT_PRICE;

        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(generator.next6()));
        }
        return tickets;
    }
}
