package lotto.domain.service;

import lotto.util.ExceptionMessage;
import lotto.domain.generator.NumberGenerator;
import lotto.domain.ticket.Lotto;
import lotto.domain.ticket.Lottos;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    private static final int LOTTO_PRICE = 1000;
    private final NumberGenerator generator;

    public LottoMachine(NumberGenerator generator) {
        this.generator = generator;
    }

    public Lottos purchase(int amount) {
        validateAmount(amount);
        int count = amount / LOTTO_PRICE;

        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(generator.generate()));
        }
        return new Lottos(tickets);
    }

    private void validateAmount(int amount) {
        if (amount < LOTTO_PRICE || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ExceptionMessage.NOT_DIVISIBLE_BY_THOUSAND.get());
        }
    }
}
