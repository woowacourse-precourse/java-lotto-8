package lotto;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {
    // Lotto 결과 계산
    public Map<Rank, Integer> calculateResults(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos) {
            Rank rank = calculateRank(lotto, winningNumbers);
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }

        return results;
    }

    // 각 로또의 일치 개수 계산
    private Rank calculateRank(Lotto lotto, WinningNumbers winningNumbers) {
        int matchCount = 0;
        for (int number : lotto.getNumbers()) {
            if (winningNumbers.getWinningNumbers().contains(number)) {
                matchCount++;
            }
        }

        boolean hasBonus = lotto.getNumbers().contains(winningNumbers.getBonusNumber());
        return Rank.valueOf(matchCount, hasBonus);
    }

    // 수익률 계산 (소수점 첫째 자리까지 반올림)
    public double calculateProfitRate(Map<Rank, Integer> results, int purchaseAmount) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();

        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10.0) / 10.0;
    }
}