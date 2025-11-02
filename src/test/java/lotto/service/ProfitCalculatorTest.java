package lotto.service;

import lotto.domain.value.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProfitCalculatorTest {

    @DisplayName("수익률을 계산한다")
    @Test
    void calculate() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(8000);
        int totalPrize = 5000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("수익률을 소수점 첫째 자리에서 반올림한다")
    @Test
    void calculateWithRounding() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(14000);
        int totalPrize = 5000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(35.7);
    }

    @DisplayName("수익률 100%를 계산한다")
    @Test
    void calculateWithHundredPercent() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(8000);
        int totalPrize = 8000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(100.0);
    }

    @DisplayName("수익률 0%를 계산한다")
    @Test
    void calculateWithZeroPercent() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(8000);
        int totalPrize = 0;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("투자금이 0원이면 수익률은 0%이다")
    @Test
    void calculateWithZeroInvestment() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(0);
        int totalPrize = 0;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("수익률 200% 이상을 계산한다")
    @Test
    void calculateWithOverTwoHundredPercent() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(8000);
        int totalPrize = 18000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(225.0);
    }

    @DisplayName("소수점 반올림 케이스 - 올림")
    @Test
    void calculateWithRoundingUp() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(1000);
        int totalPrize = 626;  // 62.6%

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(62.6);
    }

    @DisplayName("소수점 반올림 케이스 - 내림")
    @Test
    void calculateWithRoundingDown() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(1000);
        int totalPrize = 624;  // 62.4%

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(62.4);
    }

    @DisplayName("소수점 반올림 케이스 - 0.5 올림")
    @Test
    void calculateWithRoundingHalf() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(1000);
        int totalPrize = 625;  // 62.5%

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("큰 금액의 수익률을 계산한다")
    @Test
    void calculateWithLargeAmount() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(100000);
        int totalPrize = 2031555000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(2031555.0);
    }

    @DisplayName("1등 당첨 수익률을 계산한다")
    @Test
    void calculateWithFirstRank() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(8000);
        int totalPrize = 2_000_000_000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(25000000.0);
    }

    @DisplayName("작은 수익의 수익률을 계산한다")
    @Test
    void calculateWithSmallProfit() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(10000);
        int totalPrize = 5000;

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(50.0);
    }

    @DisplayName("복잡한 소수점 반올림을 처리한다")
    @Test
    void calculateWithComplexRounding() {
        ProfitCalculator calculator = new ProfitCalculator();
        Money investment = new Money(7000);
        int totalPrize = 4444;  // 63.48...%

        double profitRate = calculator.calculate(investment, totalPrize);

        assertThat(profitRate).isEqualTo(63.5);
    }
}
