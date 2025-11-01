package lotto.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class ProfitCalculatorTest {

    @DisplayName("수익률을 정확하게 계산하고 소수점 둘째 자리에서 반올림한다.")
    @ParameterizedTest
    @CsvSource(value = {"5000,8000,62.5", "30000000,8000,375000.0", "0,8000,0.0", "1500000,10000,15000.0"}, delimiter = ',')
    void calculateYield_calculatesCorrectlyAndRounds(int totalPrize, int inputMoney, double expectedYield) {
        double actualYield = ProfitCalculator.calculateYield(totalPrize, inputMoney);
        assertThat(actualYield).isEqualTo(expectedYield);
    }
}
