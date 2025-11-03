package lotto.domain;

import lotto.Lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> statistics;

    public LottoResult(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        this.statistics = new EnumMap<>(Rank.class);
        for (Lotto lotto : purchasedLottos) {
            Rank rank = winningLotto.calculateRank(lotto);
            statistics.merge(rank, 1, Integer::sum);
        }
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrizeMoney = statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();

        if (purchaseAmount == 0) {
            return 0.0;
        }

        double profitRate = (double) totalPrizeMoney / purchaseAmount * 100;
        return Math.round(profitRate * 10.0) / 10.0;
    }
}
