package lotto.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private static final int PERCENTAGE = 100;
    private static final double DECIMAL_SCALE = 10.0;
    
    private final Map<WinningRank, Integer> statistics;

    public LottoResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        this.statistics = calculateStatistics(lottos, winningNumbers);
    }

    // 각 등수별 당첨 개수 집계
    private Map<WinningRank, Integer> calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<WinningRank, Integer> rankStatistics = initializeStatistics();
        
        for (Lotto lotto : lottos) {
            WinningRank rank = winningNumbers.calculateRank(lotto);
            rankStatistics.put(rank, rankStatistics.get(rank) + 1);
        }
        
        return rankStatistics;
    }

    // 통계 맵 초기화
    private Map<WinningRank, Integer> initializeStatistics() {
        Map<WinningRank, Integer> statistics = new HashMap<>();
        for (WinningRank rank : WinningRank.values()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }

    public Map<WinningRank, Integer> getStatistics() {
        return new HashMap<>(statistics);
    }

    // 총 당첨 금액 계산
    public long getTotalPrize() {
        long totalPrize = 0;
        
        for (Map.Entry<WinningRank, Integer> entry : statistics.entrySet()) {
            WinningRank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrize() * count;
        }
        
        return totalPrize;
    }

    // 수익률 계산 (소수점 둘째 자리에서 반올림)
    public double calculateProfitRate(int purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        
        long totalPrize = getTotalPrize();
        double rate = (double) totalPrize / purchaseAmount * PERCENTAGE;
        
        return Math.round(rate * DECIMAL_SCALE) / DECIMAL_SCALE;  // 소수점 둘째 자리에서 반올림
    }
}