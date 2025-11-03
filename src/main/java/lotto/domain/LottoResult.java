package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private static final long INITIAL_COUNT = 0L;
    private static final long INCREMENT = 1L;
    private static final double PERCENT = 100.0;

    private final Map<Ranking, Long> counts;
    private final long totalPrize;
    private final double yieldPercent;

    private LottoResult(Map<Ranking, Long> counts, long totalPrize, double yieldPercent) {
        this.counts = new EnumMap<>(counts);
        this.totalPrize = totalPrize;
        this.yieldPercent = yieldPercent;
    }

    public static LottoResult from(LottoTicket ticket,
                                   WinningLottoNumbers winning,
                                   LottoPurchaseAmount purchaseAmount) {
        Map<Ranking, Long> counts = calculateRanking(ticket, winning);
        long totalPrize = calculateTotalPrize(counts);
        double yield = calculateYield(totalPrize, purchaseAmount.getAmount());

        return new LottoResult(counts, totalPrize, yield);
    }

    private static Map<Ranking, Long> calculateRanking(LottoTicket ticket, WinningLottoNumbers winning) {
        Map<Ranking, Long> counts = new EnumMap<>(Ranking.class);
        for (Lotto lotto : ticket.getLottoTicket()) {
            Ranking ranking = winning.rankOf(lotto);
            counts.merge(ranking, INCREMENT, Long::sum);
        }
        return counts;
    }

    private static long calculateTotalPrize(Map<Ranking, Long> counts) {
        return counts.entrySet().stream()
                .mapToLong(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

    private static double calculateYield(long totalPrize, int purchaseAmountWon) {
        if (purchaseAmountWon <= 0) {
            return 0.0;
        }
        return (totalPrize * PERCENT) / purchaseAmountWon;
    }

    public double yieldPercent() {
        return yieldPercent;
    }

    public long countOf(Ranking ranking) {
        return counts.getOrDefault(ranking, INITIAL_COUNT);
    }

}
