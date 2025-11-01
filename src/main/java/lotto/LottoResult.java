package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Integer, Integer> matchCount = new HashMap<>();
    private int secondPrizeCount = 0;
    private final double profitRate;

    private static final Map<Integer, Integer> REWARD = Map.of(
            3, 5_000,
            4, 50_000,
            5, 1_500_000,
            6, 2_000_000_000
    );

    public LottoResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        int totalReward = 0;

        for (Lotto lotto : lottos) {
            int count = lotto.countMatch(winningNumbers);

            if (count == 5 && lotto.hasBonus(bonusNumber)) {
                secondPrizeCount++;
                totalReward += 30_000_000;
                continue;
            }
            if (REWARD.containsKey(count)) {
                matchCount.put(count, matchCount.getOrDefault(count, 0) + 1);
                totalReward += REWARD.get(count);
            }
        }
        int totalSpent = lottos.size() * 1_000;
        profitRate = Math.round(((double) totalReward / totalSpent * 100) * 10) / 10.0;
    }

    public Map<Integer, Integer> getMatchCount() {
        return matchCount;
    }

    public int getSecondPrizeCount() {
        return secondPrizeCount;
    }

    public double calculateProfitRate() {
        return profitRate;
    }
}