package lotto.Dto;

import java.util.Map;

public class LottoResult {
    private final LottoTickets purchasedTickets;  // 구매한 로또들
    private final Map<Rank, Integer> rankStatistics;   // 등수별 당첨 개수
    private final double profitRate;                    // 수익률

    public LottoResult(LottoTickets purchasedTickets,
                       Map<Rank, Integer> rankStatistics,
                       double profitRate) {
        this.purchasedTickets = purchasedTickets;
        this.rankStatistics = rankStatistics;
        this.profitRate = profitRate;
    }

    public LottoTickets getPurchasedTickets() {
        return purchasedTickets;
    }

    public Map<Rank, Integer> getRankStatistics() {
        return rankStatistics;
    }

    public double getProfitRate() {
        return profitRate;
    }

    public int getPurchasedCount() {
        return purchasedTickets.size();
    }
}