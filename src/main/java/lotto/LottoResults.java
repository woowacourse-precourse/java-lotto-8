package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResults {

    private static final int LOTTO_PRICE = 1000;
    private final Map<Rank, Integer> rankCounts;
    private final long totalPrize;
    private final double profitRate;

    public LottoResults(List<Lotto> lottos, WinningLotto winningLotto) {
        this.rankCounts = aggregateResults(lottos, winningLotto);
        this.totalPrize = calculateTotalPrize();
        this.profitRate = calculateProfitRate(lottos.size());
    }

    public int getRankCount(Rank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public long getTotalPrize() {
        return totalPrize;
    }

    public double getProfitRate() {
        return profitRate;
    }

    private Map<Rank, Integer> aggregateResults(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Lotto lotto : lottos) {
            Rank rank = determineRank(lotto, winningLotto);
            counts.put(rank, counts.getOrDefault(rank, 0) + 1);
        }
        return counts;
    }

    private Rank determineRank(Lotto lotto, WinningLotto winningLotto) {
        int matchCount = lotto.countMatchingNumbers(winningLotto.getNumbers());
        boolean bonusMatch = lotto.getNumbers().contains(winningLotto.getBonusNumber());
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private long calculateTotalPrize() {
        long total = 0;
        for (Map.Entry<Rank, Integer> entry : rankCounts.entrySet()) {
            total += entry.getKey().getPrize() * entry.getValue();
        }
        return total;
    }

    private double calculateProfitRate(int lottoCount) {
        long investmentAmount = (long) lottoCount * LOTTO_PRICE;
        if (investmentAmount == 0) {
            return 0.0;
        }
        return Math.round((double) totalPrize / investmentAmount * 10000) / 100.0;
    }
}