package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoResult {
    private final Map<Rank, Integer> statistics;
    private final long purchaseAmount;

    public LottoResult(long purchaseAmount, List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        this.purchaseAmount = purchaseAmount;
        this.statistics = initStatistics(purchasedLottos, winningLotto);
    }

    private Map<Rank, Integer> initStatistics(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }

        purchasedLottos.stream()
                .map(winningLotto::match)
                .filter(rank -> rank != Rank.MISS)
                .forEach(rank -> result.put(rank, result.get(rank) + 1));

        return result.entrySet().stream()
                .filter(entry -> entry.getKey() != Rank.MISS)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public long calculateTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    public double calculateYield() {
        long totalPrize = calculateTotalPrize();
        double yield = (double) totalPrize / purchaseAmount * 100;

        return Math.round(yield * 100.0) / 100.0;
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }
}
