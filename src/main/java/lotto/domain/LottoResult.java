package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Prize, Integer> statistics;

    public LottoResult(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        this.statistics = new EnumMap<>(Prize.class);
        initializeStats();
        calculateStats(purchasedLottos, winningLotto);
    }

    private void initializeStats() {
        for (Prize prize : Prize.values()) {
            statistics.put(prize, 0);
        }
    }

    private void calculateStats(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        for (Lotto lotto : purchasedLottos) {
            Prize prize = winningLotto.check(lotto);
            statistics.merge(prize, 1, Integer::sum);
        }
    }

    public Map<Prize, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }

    public double calculateROI(int purchaseAmount) {
        long totalPrizeMoney = 0;
        for (Map.Entry<Prize, Integer> entry : statistics.entrySet()) {
            totalPrizeMoney += (long) entry.getKey().getPrizeMoney() * entry.getValue();
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return ((double) totalPrizeMoney / purchaseAmount) * 100.0;
    }
}
