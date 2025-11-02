package lotto.model;

import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> rankCount;
    private final int totalTickets;

    public LottoResult(Map<LottoRank, Integer> rankCount, int totalTickets) {
        this.rankCount = rankCount;
        this.totalTickets = totalTickets;
    }

    public Map<LottoRank, Integer> getRankCount() {
        return rankCount;
    }

    public double getProfitRate() {
        long totalPrize = rankCount.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();
        double spent = totalTickets * 1000.0;
        return Math.round((totalPrize / spent * 100) * 10) / 10.0;
    }

}
