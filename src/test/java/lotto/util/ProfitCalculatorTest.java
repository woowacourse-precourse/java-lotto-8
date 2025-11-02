package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

import lotto.common.util.ProfitCalculator;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ProfitCalculatorTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 수익률은_소수점_둘째_자리에서_반올림하여_반환한다() {
            assertAll(
                    () -> assertThat(ProfitCalculator.calculate(5000, 8000)).isEqualTo("62.5%"),
                    () -> assertThat(ProfitCalculator.calculate(1255, 2000)).isEqualTo("62.8%"),
                    () -> assertThat(ProfitCalculator.calculate(0, 8000)).isEqualTo("0.0%"),
                    () -> assertThat(ProfitCalculator.calculate(3000, 3000)).isEqualTo("100.0%")
            );
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 분모가_0이면_예외가_발생한다() {
            assertThatThrownBy(() -> ProfitCalculator.calculate(1000, 0))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
