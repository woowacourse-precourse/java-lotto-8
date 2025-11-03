package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.Lotto;

public class LottoResult {
    private final Map<Rank, Integer> statistics;

    public LottoResult(List<Lotto> userLottos, WinningLotto winningLotto) {
        this.statistics = new EnumMap<>(Rank.class);
        initializeStatistics();
        calculateStatistics(userLottos, winningLotto);
    }

    private void initializeStatistics() {
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
    }

    private void calculateStatistics(List<Lotto> userLottos, WinningLotto winningLotto) {
        for (Lotto userLotto : userLottos) {
            Rank rank = winningLotto.calculateRank(userLotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }

    public double calculateReturnRate(int purchaseAmount) {
        double totalPrize = 0;
        for (Rank rank : statistics.keySet()) {
            totalPrize += (double) rank.getPrizeMoney() * statistics.get(rank);
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }
        return (totalPrize / purchaseAmount) * 100.0;
    }
}