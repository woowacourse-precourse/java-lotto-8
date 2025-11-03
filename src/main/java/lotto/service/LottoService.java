package lotto.service;

import lotto.Lotto;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.generator.LottoNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class LottoService {
    private final LottoNumberGenerator generator;

    public LottoService(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> issueTickets(Money money) {
        int count = money.ticketCount();
        List<Lotto> tickets = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(generator.generate()));
        }
        return tickets;
    }


}