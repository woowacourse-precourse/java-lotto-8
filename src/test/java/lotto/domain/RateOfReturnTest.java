package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RateOfReturnTest {

    @DisplayName("총 상금과 구입 금액을 기반으로 수익률을 계산한다")
    @Test
    void calculateRateOfReturn() {
        long totalPrize = 5000;
        int purchaseAmount = 8000;

        double rateOfReturn = RateOfReturn.calculate(totalPrize, purchaseAmount);

        assertThat(rateOfReturn).isEqualTo(62.5);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림한다")
    @Test
    void roundToSecondDecimal() {
        long totalPrize = 3333;
        int purchaseAmount = 10000;

        double rateOfReturn = RateOfReturn.calculate(totalPrize, purchaseAmount);

        assertThat(rateOfReturn).isEqualTo(33.3);
    }


}

