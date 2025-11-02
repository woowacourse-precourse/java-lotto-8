package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Statistics {
    private final Map<Rank, Integer> result;

    public Statistics(Lottos userLottos, WinningLotto winningLotto) {
        this.result = new EnumMap<>(Rank.class);
        initializeResult();
        calculate(userLottos, winningLotto);
    }

    private void initializeResult() {
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
    }

    private void calculate(Lottos userLottos, WinningLotto winningLotto) {
        for (Lotto lotto : userLottos.getLottos()) {
            Rank rank = winningLotto.calculateRank(lotto);
            result.put(rank, result.get(rank) + 1);
        }
    }

    public Map<Rank, Integer> getResult() {
        return result;
    }

    public double calculateProfitRate(PurchaseAmount purchaseAmount) {
        long totalPrize = getTotalPrize();
        double rate = (double) totalPrize / purchaseAmount.getAmount();
        return rate * 100.0;
    }

    private long getTotalPrize() {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += (long) rank.getPrizeMoney() * result.get(rank);
        }
        return totalPrize;
    }
}
