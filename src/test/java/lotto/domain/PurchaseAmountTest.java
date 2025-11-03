package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class PurchaseAmountTest {
    @Test
    void 구입_금액은_1000원_단위가_아니면_예외() {
        assertThatThrownBy(() -> PurchaseAmount.of(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 티켓_장수() {
        PurchaseAmount amt = PurchaseAmount.of(3000);
        assertThat(amt.ticketCount()).isEqualTo(3);
        assertThat(amt.value()).isEqualTo(3000);
    }
}
