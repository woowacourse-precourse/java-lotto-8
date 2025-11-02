package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResultCalculator {

    public Map<Rank, Integer> calculateResults(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> results = initializeResultsMap();
        
        for (Lotto lotto : userLottos) {
            Rank rank = determineRank(lotto, winningLotto);
            results.put(rank, results.get(rank) + 1);
        }
        
        return results;
    }

    public double calculateProfitRate(Map<Rank, Integer> results, int purchaseAmount) {
        long totalPrize = calculateTotalPrize(results);
        
        double profitRate = (double) totalPrize / purchaseAmount * 100.0;

        return Math.round(profitRate * 10.0) / 10.0;
    }

    private Rank determineRank(Lotto lotto, WinningLotto winningLotto) {
        int matchCount = getMatchCount(lotto, winningLotto.getWinningLotto());
        boolean bonusMatch = hasBonusMatch(lotto, winningLotto.getBonusNumber());
        
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private int getMatchCount(Lotto lotto, Lotto winningLottoNumbers) {
        List<Integer> userNumbers = lotto.getNumbers();
        List<Integer> winningNumbers = winningLottoNumbers.getNumbers();
        
        return (int) userNumbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }

    private boolean hasBonusMatch(Lotto lotto, int bonusNumber) {
        return lotto.getNumbers().contains(bonusNumber);
    }

    private Map<Rank, Integer> initializeResultsMap() {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
        return results;
    }

    private long calculateTotalPrize(Map<Rank, Integer> results) {
        long totalPrize = 0L;
        for (Map.Entry<Rank, Integer> entry : results.entrySet()) {
            Rank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += rank.getPrizeMoney() * count;
        }
        return totalPrize;
    }
}