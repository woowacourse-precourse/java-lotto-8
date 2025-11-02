package lotto.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Integer, Integer> rankCount = new HashMap<>();

    public void addResult(Lotto lotto, List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = (int) lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
        boolean hasBonus = lotto.getNumbers().contains(bonusNumber);
        int rank = 0;
        if (matchCount == 6) {
            rank = 1;
        }
        if (matchCount == 5 && hasBonus) {
            rank = 2;
        }
        if (matchCount == 5 && !hasBonus) {
            rank = 3;
        }
        if (matchCount == 4) {
            rank = 4;
        }
        if (matchCount == 3) {
            rank = 5;
        }
        if (rank > 0) {
            rankCount.put(rank, rankCount.getOrDefault(rank, 0) + 1);
        }
    }

    public Map<Integer, Integer> getRankCount() {
        return rankCount;
    }

    public long calculateTotalPrize() {
        return rankCount.getOrDefault(5, 0) * 5000L +
                rankCount.getOrDefault(4, 0) * 50000L +
                rankCount.getOrDefault(3, 0) * 1_500_000L +
                rankCount.getOrDefault(2, 0) * 30_000_000L +
                rankCount.getOrDefault(1, 0) * 2_000_000_000L;
    }
}
