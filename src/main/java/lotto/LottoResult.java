package lotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);
    private long totalPrize = 0;

    public LottoResult() {
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
    }

    public void addResult(Lotto lotto, WinningNumbers winning) {
        int matchCount = (int) lotto.getNumbers().stream()
                .filter(winning.getNumbers()::contains)
                .count();
        boolean bonusMatch = lotto.getNumbers().contains(winning.getBonusNumber());
        Rank rank = Rank.of(matchCount, bonusMatch);
        results.put(rank, results.get(rank) + 1);
        totalPrize += rank.getPrize();
    }

    public double getProfitRate(int spentMoney) {
        if (spentMoney == 0) return 0.0;
        double rate = ((double) totalPrize / spentMoney) * 100;
        return Math.round(rate * 10) / 10.0;
    }

    public Map<Rank, Integer> getResults() {
        return new EnumMap<>(results); // 복사본 반환
    }
}
