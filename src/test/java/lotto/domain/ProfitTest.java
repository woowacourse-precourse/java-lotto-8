package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProfitTest {

    @DisplayName("정상적인 총 상금일 경우 수익률을 계산한다")
    @Test
    void 정상_수익률_계산() {
        Profit profit = Profit.of(5_000, 8_000);

        assertThat(profit.getRate()).isEqualTo(62.5);
    }

    @DisplayName("int 범위를 넘는 총 상금일 경우에도 수익률을 계산한다")
    @Test
    void int_범위_초과_수익률_계산() {
        long totalPrize = 3_000_000_000L;
        int purchaseAmount = 2_147_483_000;

        Profit profit = Profit.of(totalPrize, purchaseAmount);

        assertThat(profit.getRate()).isEqualTo(139.7);
    }
}