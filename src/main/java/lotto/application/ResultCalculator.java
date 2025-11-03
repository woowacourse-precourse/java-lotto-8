package lotto.application;

import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static lotto.support.Constants.INTERNAL_SCALE;
import static lotto.support.Constants.OUTPUT_SCALE;

public final class ResultCalculator {

    private ResultCalculator() {}

    public static Map<Rank, Integer> tallyRanks(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> tally = new EnumMap<>(Rank.class);
        for (Lotto lotto : lottos) {
            int matches = winning.countMatches(lotto);
            boolean bonus = winning.isBonusMatched(lotto);
            Rank rank = Rank.of(matches, bonus);
            tally.put(rank, tally.getOrDefault(rank, 0) + 1);
        }
        return tally;
    }

    public static long totalPrize(Map<Rank, Integer> tally) {
        long sum = 0L;
        for (Map.Entry<Rank, Integer> e : tally.entrySet()) {
            sum += e.getKey().getPrize() * e.getValue();
        }
        return sum;
    }

    public static String profitRate(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0) return "0.0%";
        BigDecimal prize = BigDecimal.valueOf(totalPrize);
        BigDecimal cost = BigDecimal.valueOf(purchaseAmount);
        BigDecimal rate = prize
                .divide(cost, INTERNAL_SCALE, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(OUTPUT_SCALE, RoundingMode.HALF_UP);
        return rate.toPlainString() + "%";
    }
}
