package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProfitCalculatorTest {

    @Test
    @DisplayName("수익률은 소수점 첫째 자리까지 반올림")
    void rateRounding() {
        String r1 = ProfitCalculator.rateAsPercent(6250, 10000); // 62.5%
        assertThat(r1).isEqualTo("62.5%");

        String r2 = ProfitCalculator.rateAsPercent(10000, 10000); // 100.0%
        assertThat(r2).isEqualTo("100.0%");
    }

    @Test
    @DisplayName("구입 금액 0 이하면 예외")
    void invalidPurchase() {
        assertThatThrownBy(() -> ProfitCalculator.rateAsPercent(0, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
