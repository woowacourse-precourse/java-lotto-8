package lotto;

import java.util.ArrayList;
import java.util.List;

public class WinningStatistics {
    private final List<LottoResult> results;
    private final int purchaseAmount;

    public WinningStatistics(Lottos lottos, List<Integer> winningNumbers, int bonusNumber, int purchaseAmount) {
        this.results = calculateResults(lottos, winningNumbers, bonusNumber);
        this.purchaseAmount = purchaseAmount;
    }

    private List<LottoResult> calculateResults(Lottos lottos, List<Integer> winningNumbers, int bonusNumber) {
        List<LottoResult> lottoResults = new ArrayList<>();
        for (Lotto lotto : lottos.getLottos()) {
            lottoResults.add(new LottoResult(lotto, winningNumbers, bonusNumber));
        }
        return lottoResults;
    }

    public int countByRank(Rank rank) {
        return (int) results.stream()
                .filter(result -> result.getRank() == rank)
                .count();
    }

    public int getTotalPrize() {
        return results.stream()
                .mapToInt(result -> result.getRank().getPrize())
                .sum();
    }

    public double calculateProfitRate() {
        double profitRate = (double) getTotalPrize() / purchaseAmount * 100;
        return Math.round(profitRate * 10) / 10.0;
    }
}

