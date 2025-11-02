package lotto.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.PrizeInfo;
import lotto.domain.WinningLotto;

public class LottoResultService {
    public Map<PrizeInfo, Long> calculateLottoResults(List<Lotto> purchased, WinningLotto winning) {
        Map<PrizeInfo, Long> results = initResult();
        for (Lotto lotto : purchased) {
            int matchCount = lotto.getMatchCount(winning.getWinningLotto());
            boolean bonus = lotto.hasBonus(winning.getBonusNumber());
            PrizeInfo prizeInfo = PrizeInfo.from(matchCount, bonus);
            results.put(prizeInfo, results.get(prizeInfo) + 1);
        }
        return results;
    }

    public double calculateYield(Map<PrizeInfo, Long> results, long purchaseAmount) {
        BigDecimal totalPrizeBd = new BigDecimal(calculateTotalPrize(results));
        BigDecimal purchaseAmountBd = new BigDecimal(purchaseAmount);

        BigDecimal yieldPercent = totalPrizeBd
                .divide(purchaseAmountBd, 10, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));

        BigDecimal rounded = yieldPercent.setScale(1, RoundingMode.HALF_UP);
        return rounded.doubleValue();
    }

    private long calculateTotalPrize(Map<PrizeInfo, Long> results) {
        long totalPrize = 0L;
        for (Map.Entry<PrizeInfo, Long> entry : results.entrySet()) {
            PrizeInfo prizeInfo = entry.getKey();
            long count = entry.getValue();
            totalPrize += prizeInfo.getPrize() * count;
        }
        return totalPrize;
    }

    private Map<PrizeInfo, Long> initResult() {
        Map<PrizeInfo, Long> counts = new EnumMap<>(PrizeInfo.class);
        for (PrizeInfo prizeInfo : PrizeInfo.values()) {
            counts.put(prizeInfo, 0L);
        }
        return counts;
    }
}
