package lotto;

import lotto.domain.PurchaseAmount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PurchaseAmountTest {

    @DisplayName("금액이 0원 이하이면 예외 발생")
    @Test
    void 금액이_0또는음수면_예외() {
        assertThatThrownBy(() -> new PurchaseAmount(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("양수여야 합니다.");

        assertThatThrownBy(() -> new PurchaseAmount(-1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("양수여야 합니다.");
    }

    @DisplayName("금액이 1000원 단위가 아니면 예외 발생")
    @Test
    void 금액이_1000단위아니면_예외() {
        assertThatThrownBy(() -> new PurchaseAmount(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위여야 합니다.");
    }

    @DisplayName("정상 금액이면 객체가 생성되고 티켓 개수가 계산된다")
    @Test
    void 정상_생성() {
        PurchaseAmount amount = new PurchaseAmount(1000);

        assertThat(amount.value()).isEqualTo(1000);
        assertThat(amount.ticketCount()).isEqualTo(1);
    }
}
