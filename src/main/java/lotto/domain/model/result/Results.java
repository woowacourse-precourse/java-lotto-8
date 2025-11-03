package lotto.domain.model.result;

import lotto.domain.model.Tickets;
import lotto.domain.model.WinningNumbers;
import lotto.domain.policy.RankingPolicy;
import lotto.domain.rule.Rank;

import java.math.BigDecimal;
import java.util.Map;

public class Results {
    private final RankTally tally;
    private final PrizeTotal total;
    private final ProfitRate rate;

    private Results(RankTally tally, PrizeTotal total, ProfitRate rate) {
        this.tally = tally;
        this.total = total;
        this.rate = rate;
    }

    public static Results from(Tickets tickets,
                               WinningNumbers winningNumbers,
                               RankingPolicy policy,
                               long purchaseAmount) {
        RankTally tally = RankTally.from(tickets, winningNumbers, policy);
        PrizeTotal total = PrizeTotal.from(tally.asMap());
        ProfitRate rate = ProfitRate.of(total.getAmount(), purchaseAmount);
        return new Results(tally, total, rate);
    }

    public long countOf(Rank rank) {
        return tally.countOf(rank);
    }

    public long totalPrize() {
        return total.getAmount();
    }

    public BigDecimal profitRatePercent() {
        return rate.getPercent();
    }

    public Map<Rank, Long> asMap() {
        return tally.asMap();
    }
}
