// PurchaseAmountTest.java
package lotto;

import lotto.model.PurchaseAmount;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class PurchaseAmountTest {
    @Test
    void 공백이면_예외() {
        assertThatThrownBy(() -> PurchaseAmount.from(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
    @Test
    void 단위_오류이면_예외() {
        assertThatThrownBy(() -> PurchaseAmount.from("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 정상값이면_장수_계산() {
        assertThat(PurchaseAmount.from("8000").toTicketCount()).isEqualTo(8);
    }
}
