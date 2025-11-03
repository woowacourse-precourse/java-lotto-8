package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProfitRateTest {

    @Test
    @DisplayName("총 상금과 구입 금액으로 수익률을 정확히 계산해야 한다")
    void shouldCalculateProfitRate_givenTotalPrizeAndSpentMoney() {
        // given
        long totalPrize = 5000;
        Money spentMoney = new Money(8000);
        BigDecimal expected = BigDecimal.valueOf(62.5);

        // when
        ProfitRate profitRate = ProfitRate.from(totalPrize, spentMoney);

        // then
        assertThat(profitRate.value()).isEqualByComparingTo(expected);
    }

    @Test
    @DisplayName("수익률은 소수점 둘째 자리에서 올바르게 반올림되어야 한다")
    void shouldRoundProfitRateToFirstDecimalPlace() {
        // given
        ProfitRate profitRate = ProfitRate.from(5555, new Money(100000));

        // when
        BigDecimal rounded = profitRate.rounded();

        // then
        assertThat(rounded).isEqualByComparingTo("5.6");
    }

    @Test
    @DisplayName("toString()은 반올림된 값과 % 기호를 포함해야 한다")
    void shouldReturnStringWithRoundedValueAndPercentSymbol() {
        // given
        ProfitRate profitRate = ProfitRate.from(5555, new Money(100000));

        // when
        String text = profitRate.toString();

        // then
        assertThat(text).isEqualTo("5.6%");
    }

    @Test
    @DisplayName("같은 수익률은 equals()와 hashCode()로 동일하게 판단되어야 한다")
    void shouldBeEqual_whenProfitRatesAreSame() {
        // given
        ProfitRate pr1 = ProfitRate.from(1000, new Money(1000));
        ProfitRate pr2 = ProfitRate.from(1000, new Money(1000));
        ProfitRate pr3 = ProfitRate.from(2000, new Money(1000));

        // when & then
        assertThat(pr1)
                .isEqualTo(pr2)
                .isNotEqualTo(pr3);

        assertThat(pr1.hashCode())
                .isEqualTo(pr2.hashCode())
                .isNotEqualTo(pr3.hashCode());
    }
}
