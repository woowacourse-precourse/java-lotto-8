package lotto;

import java.util.ArrayList;
import java.util.List;

public class WinningStatistics {
    private final List<LottoResult> results;

    public WinningStatistics(Lottos lottos, List<Integer> winningNumbers, int bonusNumber) {
        this.results = calculateResults(lottos, winningNumbers, bonusNumber);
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
}

