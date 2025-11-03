package lotto.service;

import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {
    private static final DecimalFormat PERCENT = new DecimalFormat("#,##0.0'%'");

    public Map<Rank, Integer> tally(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto lotto : lottos) {
            int match = winning.matchCount(lotto);
            boolean bonus = winning.bonusMatched(lotto);
            Rank rank = Rank.of(match, bonus);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }

    public String profitRate(Map<Rank, Integer> tally, int purchaseAmount) {
        long prizeSum = 0L;
        for (Map.Entry<Rank, Integer> e : tally.entrySet()) {
            prizeSum += (long) e.getKey().prize() * e.getValue();
        }
        BigDecimal rate = BigDecimal.valueOf(prizeSum)
                .divide(BigDecimal.valueOf(purchaseAmount), 3, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(1, RoundingMode.HALF_UP);
        return PERCENT.format(rate);
    }
}
