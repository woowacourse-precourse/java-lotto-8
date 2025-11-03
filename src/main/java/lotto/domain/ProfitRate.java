package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 로또 수익률을 나타내는 불변 값 객체. 계산 및 반올림, 출력 포맷 책임을 캡슐화한다.
 */
public final class ProfitRate {

    private static final int INTERNAL_SCALE = 10;
    private static final int DISPLAY_SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    private final BigDecimal value;

    private ProfitRate(BigDecimal value) {
        this.value = value;
    }

    /**
     * 총 상금과 구입 금액을 기반으로 수익률을 계산한다.
     *
     * @param totalPrize 총 상금
     * @param spentMoney 구입 금액
     * @return 계산된 수익률
     */
    public static ProfitRate from(long totalPrize, Money spentMoney) {
        BigDecimal rate = BigDecimal.valueOf(totalPrize)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(spentMoney.value()), INTERNAL_SCALE, ROUNDING_MODE);
        return new ProfitRate(rate);
    }

    public BigDecimal rounded() {
        return value.setScale(DISPLAY_SCALE, ROUNDING_MODE);
    }

    @Override
    public String toString() {
        return rounded().toPlainString() + "%";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProfitRate that)) {
            return false;
        }
        return value.compareTo(that.value) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value.stripTrailingZeros());
    }

    public BigDecimal value() {
        return value;
    }
}
