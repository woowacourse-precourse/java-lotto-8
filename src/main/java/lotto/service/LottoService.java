package lotto.service;

import lotto.domain.Lotto;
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

    public Result judge(List<Lotto> tickets, WinningNumbers winning) {
        Result result = new Result();
        for (Lotto ticket : tickets) {
            int matches = winning.countMatches(ticket);
            boolean bonus = winning.isBonusMatched(ticket);
            Rank rank = Rank.of(matches, bonus);
            if (rank != Rank.NONE) result.add(rank);
        }
        return result;
    }

    public double yieldRate(Result result, Money money) {
        if (money.amount() == 0) return 0.0;
        return (result.totalPrize() * 100.0) / money.amount();
    }
}