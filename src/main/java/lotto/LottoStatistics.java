package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoStatistics {

    private final Map<Rank, Integer> rankCounts;
    private final double profitRate;

    public LottoStatistics(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        this.rankCounts = calculateRankCounts(purchasedLottos, winningLotto);
        this.profitRate = calculateProfitRate(purchasedLottos.size());
    }

    // 1. 등수별 개수 집계
    private Map<Rank, Integer> calculateRankCounts(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, 0); // 맵 초기화
        }

        for (Lotto lotto : purchasedLottos) {
            Rank rank = winningLotto.match(lotto);
            counts.put(rank, counts.get(rank) + 1);
        }
        return counts;
    }

    // 수익률 계산
    private double calculateProfitRate(int purchaseCount) {
        long totalWinnings = calculateTotalWinnings();
        long purchaseAmount = purchaseCount * 1000L;

        if (purchaseAmount == 0) {
            return 0.0;
        }
        // (총 당첨금 / 구매 금액) * 100
        return ((double) totalWinnings / purchaseAmount) * 100.0;
    }

    // 총 당첨금 계산
    private long calculateTotalWinnings() {
        long total = 0L;
        for (Map.Entry<Rank, Integer> entry : this.rankCounts.entrySet()) {
            total += entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return total;
    }

    public Map<Rank, Integer> getRankCounts() {
        return rankCounts;
    }

    public double getProfitRate() {
        return profitRate;
    }
}
