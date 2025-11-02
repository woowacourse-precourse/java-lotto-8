package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final List<Lotto> purchasedLottos;
    private final int purchase;

    public Lottos(List<Lotto> purchasedLottos, int purchase) {
        this.purchasedLottos = purchasedLottos;
        this.purchase = purchase;
    }

    public Map<LottoResult, Integer> calculateResults(Lotto winningLotto, int bonusNumber) {
        Map<LottoResult, Integer> results = initializeResults();

        for (Lotto purchasedLotto : purchasedLottos) {
            LottoResult rank = determineRank(purchasedLotto, winningLotto, bonusNumber);
            if (rank != LottoResult.MISS) {
                results.put(rank, results.getOrDefault(rank, 0) + 1);
            }
        }

        return results;
    }

    private Map<LottoResult, Integer> initializeResults() {
        Map<LottoResult, Integer> results = new HashMap<>();
        for (LottoResult rank : LottoResult.getWinningRanks()) {
            results.put(rank, 0);
        }
        return results;
    }

    public LottoResult determineRank(Lotto purchasedLotto, Lotto winningLotto, int bonusNumber) {
        int matchCount = purchasedLotto.countMatch(winningLotto);
        boolean matchBonus = purchasedLotto.containsNumber(bonusNumber);

        return LottoResult.findRank(matchCount, matchBonus);
    }

    public long calculateTotalPrize(Map<LottoResult, Integer> results) {
        long totalPrize = 0;
        for (Map.Entry<LottoResult, Integer> entry : results.entrySet()) {
            LottoResult rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrize() * count;
        }
        return totalPrize;
    }

    public double calculateROI(long totalPrize) {
        double rawROI = ((double) totalPrize / purchase) * 100;

        return Math.round(rawROI * 10.0) / 10.0;
    }
}