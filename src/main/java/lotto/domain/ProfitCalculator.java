package lotto.domain;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class ProfitCalculator {
    // 상수
    private static final int SCALE_ONE_DECIMAL = 1;

    // 멤버 변수 없음

    // 생성자 없음

    // 메서드
    public static String rateAsPercent(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1 이상이어야 합니다.");
        }
        BigDecimal prize = new BigDecimal(totalPrize);
        BigDecimal purchase = new BigDecimal(purchaseAmount);
        BigDecimal hundred = new BigDecimal("100");
        BigDecimal rate = prize.multiply(hundred).divide(purchase, SCALE_ONE_DECIMAL, BigDecimal.ROUND_HALF_UP);
        return formatWithComma(rate) + "%";
    }

    private static String formatWithComma(BigDecimal value) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.KOREA);
        nf.setMinimumFractionDigits(SCALE_ONE_DECIMAL);
        nf.setMaximumFractionDigits(SCALE_ONE_DECIMAL);
        return nf.format(value);
    }
}
