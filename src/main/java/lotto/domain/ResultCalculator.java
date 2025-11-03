package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {

    public Map<LottoRank, Integer> getStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<LottoRank, Integer> statistics = new HashMap<>();
        for (LottoRank rank : LottoRank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto purchasedLotto : lottos) {
            LottoRank rank = calculateRankForSingleLotto(purchasedLotto, winningLotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
    }

    private LottoRank calculateRankForSingleLotto(Lotto purchasedLotto, WinningLotto winningLotto) {
        int matchCount = countMatchingNumbers(purchasedLotto, winningLotto);
        boolean bonusMatch = checkBonusMatch(purchasedLotto, winningLotto);
        return LottoRank.getRank(matchCount, bonusMatch);
    }

    private int countMatchingNumbers(Lotto purchasedLotto, WinningLotto winningLotto) {
        List<Integer> winningNumbers = winningLotto.getLotto().getNumbers();
        List<Integer> purchasedNumbers = purchasedLotto.getNumbers();
        int matchCount = 0;
        for (int myNumber : purchasedNumbers) {
            if (winningNumbers.contains(myNumber)) {
                matchCount++;
            }
        }
        return matchCount;
    }

    private boolean checkBonusMatch(Lotto purchasedLotto, WinningLotto winningLotto) {
        return purchasedLotto.getNumbers().contains(winningLotto.getBonusNumber());
    }

    public double getProfitRate(Map<LottoRank, Integer> statistics, int purchaseMoney) {
        long totalPrize = getTotalPrize(statistics);
        if (purchaseMoney == 0) {
            return 0.0;
        }
        return (double) totalPrize / purchaseMoney * 100;
    }

    private long getTotalPrize(Map<LottoRank, Integer> statistics) {
        long totalPrize = 0;
        for (LottoRank rank : statistics.keySet()) {
            totalPrize += (long) rank.prize * statistics.get(rank);
        }
        return totalPrize;
    }
}
