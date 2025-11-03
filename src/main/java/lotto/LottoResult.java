package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> resultMap = new EnumMap<>(LottoRank.class);
    private double profitRate = 0.0;

    public LottoResult(List<Lotto> publishedLottos, List<Integer> winningNumbers, int bonusNumber) {
        for (Lotto lotto : publishedLottos) {
            LottoRank rank = getRank(lotto, winningNumbers, bonusNumber);
            if (rank != null) {
                resultMap.put(rank, resultMap.getOrDefault(rank, 0) + 1);
            }
        }
    }

    private LottoRank getRank(Lotto lotto, List<Integer> winningNumbers, int bonusNumber) {
        long matchCount = lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
        boolean bonusMatched = lotto.getNumbers().contains(bonusNumber);

        return LottoRank.from((int)matchCount, bonusMatched);
    }

    public void calculateProfit(int totalMoney) {
        int totalPrize = resultMap.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
        profitRate = ((double) totalPrize / totalMoney) * 100;
    }

    public Map<LottoRank, Integer> getResultMap() {
        return resultMap;
    }

    public double getProfitRate() {
        return profitRate;
    }
}
