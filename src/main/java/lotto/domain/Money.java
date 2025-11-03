package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class Money {
    private Money() {}

    public static long sumPrize(Map<Rank, Integer> stats) {
        long sum = 0;
        for(Map.Entry<Rank, Integer> e : stats.entrySet()) {
            sum += e.getKey().prize() * e.getValue();
        }
        return sum;
    }

    public static String calculateRate(long totalPrize, long purchaseMoney) {
//        BigDecimal diff = BigDecimal.valueOf(totalPrize-purchaseMoney);
        BigDecimal rate = BigDecimal.valueOf(totalPrize).divide(BigDecimal.valueOf(purchaseMoney), 10, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
        BigDecimal roundedRate = rate.setScale(1, RoundingMode.HALF_UP);

        return String.format("총 수익률은 %s%%입니다.", roundedRate.toPlainString());
    }
}
