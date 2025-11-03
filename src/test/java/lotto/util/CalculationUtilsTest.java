package lotto.util;

import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculationUtilsTest {

    @Test
    @DisplayName("구매금액에 따른 로또 갯수 반환")
    void purchaseQuantityReturnTest() {
        int purchaseAmount = 8000;
        Assertions.assertThat(CalculationUtils.purchaseQuantityReturn(purchaseAmount)).isEqualTo(8);
    }

    @Test
    @DisplayName("총 수익률 반환 테스트")
    void calculateProfitRateTest() {
        int purchaseAmount = 8000;
        int winningAmount = 5000;
        double profitRate = CalculationUtils.calculateProfitRate(purchaseAmount, winningAmount);
        Assertions.assertThat(profitRate).isEqualTo(62.5);
    }
}