package lotto.domain;

import lotto.Lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    // 각 등수(Rank)별로 몇 번 당첨되었는지 저장
    private final Map<LottoRank, Integer> statistics;

    public LottoResult(List<Lotto> purchasedLottos, List<Integer> winningNumbers, int bonusNumber) {
        this.statistics = calculateStatistics(purchasedLottos, winningNumbers, bonusNumber);
    }

    // 당첨 통계 계산
    private Map<LottoRank, Integer> calculateStatistics(List<Lotto> purchasedLottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<LottoRank, Integer> stats = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            stats.put(rank, 0);
        }

        // 구매한 로또를 하나씩 확인
        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.getMatchCount(winningNumbers);
            boolean hasBonus = lotto.hasBonus(bonusNumber);

            // 일치 결과로 등수를 찾음
            LottoRank rank = LottoRank.valueOf(matchCount, hasBonus);

            // 해당 등수의 카운트를 1 증가
            stats.put(rank, stats.get(rank) + 1);
        }
        return stats;
    }

    // 총 당첨금 계산
    private long calculateTotalPrize() {
        long totalPrize = 0;
        for (Map.Entry<LottoRank, Integer> entry : statistics.entrySet()) {
            LottoRank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (rank.getPrizeMoney() * count);
        }
        return totalPrize;
    }

    // 총 수익률 계산
    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        if (purchaseAmount == 0) {
            return 0.0;
        }

        // (총 당첨금 / 구입 금액) * 100
        double rate = (double) totalPrize / purchaseAmount * 100.0;

        return Math.round(rate * 10.0) / 10.0;
    }

    public Map<LottoRank, Integer> getStatistics() {
        return statistics;
    }
}