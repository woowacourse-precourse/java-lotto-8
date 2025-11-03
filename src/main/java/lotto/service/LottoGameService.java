package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class LottoGameService {

    private LottoGameService() {
    }

    public static LottoGameResult play(final int amount,
                                       final List<Integer> winning,
                                       final int bonus,
                                       final NumberGenerator generator) {
        List<Lotto> tickets = LottoIssuer.issueTickets(amount, generator);
        Map<Rank, Integer> counts = ResultAggregator.aggregate(tickets, winning, bonus);
        long totalPrize = ProfitCalculator.totalPrize(counts);
        double yield = YieldCalculator.yieldRate(totalPrize, amount);

        return new LottoGameResult(
                List.copyOf(tickets),
                counts,
                totalPrize,
                yield
        );
    }
}
