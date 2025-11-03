package lotto.application;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class ResultCalculator {

    private ResultCalculator() {
    }

    /**
     * 보유한 로또들을 등수별로 집계한다.
     */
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

    /**
     * 집계 결과로 총 상금을 계산한다.
     */
    public static long totalPrize(Map<Rank, Integer> tally) {
        long sum = 0L;
        for (Map.Entry<Rank, Integer> e : tally.entrySet()) {
            long prize = e.getKey().getPrize();
            int count = e.getValue();
            sum += prize * count;
        }
        return sum;
    }

    /**
     * 총 상금과 구입 금액으로 수익률(%)을 계산하여 "X.Y%" 포맷으로 반환한다.
     * 소수 둘째 자리에서 반올림(HALF_UP)하여 소수 첫째 자리까지 표시한다.
     */
    public static String profitRate(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0) {
            return "0.0%";
        }
        BigDecimal prize = BigDecimal.valueOf(totalPrize);
        BigDecimal cost = BigDecimal.valueOf(purchaseAmount);
        BigDecimal hundred = BigDecimal.valueOf(100);

        BigDecimal rate = prize
                .divide(cost, 10, RoundingMode.HALF_UP) // 충분한 내부 스케일 확보
                .multiply(hundred)
                .setScale(1, RoundingMode.HALF_UP);     // 소수 첫째 자리
        return rate.toPlainString() + "%";
        // 출력 형식: 예) "62.5%"
    }
}
