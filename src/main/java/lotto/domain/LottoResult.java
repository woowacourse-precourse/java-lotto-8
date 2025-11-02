package lotto.domain;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;

public class LottoResult {
    private final EnumMap<Rank, Integer> results = new EnumMap<>(Rank.class);
    private final int purchaseAmount;

    public LottoResult(List<Lotto> lottos, WinningNumbers winningNumbers, Money money) {
        initializeResults();
        accumulateResults(lottos, winningNumbers);
        this.purchaseAmount = money.getPurchaseAmount();
    }

    public int countOf(Rank rank) {
        return results.get(rank);
    }

    public double calculateProfitRate() {
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    private void initializeResults() {
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
    }

    private void accumulateResults(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            Rank rank = Rank.of(winningNumbers.countMatches(lotto), winningNumbers.isBonusMatched(lotto));
            results.merge(rank, 1, Integer::sum);
        }
    }

    private long calculateTotalPrize() {
        return Arrays.stream(Rank.values())
                .mapToLong(rank -> (long) rank.getPrize() * results.get(rank))
                .sum();
    }
}
