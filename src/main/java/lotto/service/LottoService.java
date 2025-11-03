package lotto.service;

import lotto.constants.PricingConstants;
import lotto.domain.model.Tickets;
import lotto.domain.model.WinningNumbers;
import lotto.domain.model.result.Results;
import lotto.domain.model.support.TicketSupplier;
import lotto.domain.policy.RankingPolicy;

import java.util.List;
import java.util.Objects;

public class LottoService {
    private final TicketSupplier supplier;
    private final RankingPolicy policy;

    public LottoService(TicketSupplier supplier, RankingPolicy policy) {
        this.supplier = Objects.requireNonNull(supplier);
        this.policy = Objects.requireNonNull(policy);
    }

    public int calculateTicketCount(long purchaseAmount) {
        return (int) (purchaseAmount / PricingConstants.PRICE_PER_TICKET);
    }

    public Tickets purchase(long purchaseAmount) {
        return Tickets.generate(calculateTicketCount(purchaseAmount), supplier);
    }

    public WinningNumbers createWinningNumbers(List<Integer> six, int bonus) {
        return WinningNumbers.of(six,bonus);
    }

    public Results summarize(Tickets tickets, WinningNumbers winningNumbers, long purchaseAmount) {
        return Results.from(tickets, winningNumbers, policy, purchaseAmount);
    }
}
